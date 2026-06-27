package org.dromara.duty.service.impl;

import cn.hutool.core.lang.Dict;
import cn.hutool.http.HttpUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.dromara.common.json.utils.JsonUtils;
import org.dromara.duty.domain.DutyCalendar;
import org.dromara.duty.domain.DutyHolidaySyncLog;
import org.dromara.duty.mapper.DutyCalendarMapper;
import org.dromara.duty.mapper.DutyHolidaySyncLogMapper;
import org.dromara.duty.service.IDutyHolidayService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RequiredArgsConstructor
@Service
public class DutyHolidayServiceImpl implements IDutyHolidayService {

    private static final String SOURCE_URL = "https://timor.tech/api/holiday/year/";

    private final DutyCalendarMapper calendarMapper;
    private final DutyHolidaySyncLogMapper logMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean syncChinaHoliday(Integer yearValue, Boolean overwriteManual) {
        DutyHolidaySyncLog log = new DutyHolidaySyncLog();
        log.setYearValue(yearValue);
        log.setSourceUrl(SOURCE_URL + yearValue);
        try {
            String body = HttpUtil.get(log.getSourceUrl(), 10000);
            Dict root = JsonUtils.parseMap(body);
            Object holidayObj = root == null ? null : root.get("holiday");
            Dict holiday = holidayObj == null ? null : JsonUtils.getObjectMapper().convertValue(holidayObj, Dict.class);
            List<DutyCalendar> days = baseline(yearValue);
            if (holiday != null) {
                for (Map.Entry<String, Object> entry : holiday.entrySet()) {
                    Dict info = JsonUtils.getObjectMapper().convertValue(entry.getValue(), Dict.class);
                    LocalDate date = LocalDate.parse(info.getStr("date"));
                    boolean work = Boolean.TRUE.equals(info.getBool("holiday")) ? false : info.getBool("holiday") == null && Boolean.TRUE.equals(info.getBool("work"));
                    String type = work || Boolean.TRUE.equals(info.getBool("work")) ? "workday" : "holiday";
                    days.stream().filter(d -> java.sql.Date.valueOf(date).equals(d.getDutyDate())).findFirst()
                        .ifPresent(d -> {
                            d.setDateType(type);
                            d.setSourceType("sync");
                            d.setRemark(info.getStr("name"));
                        });
                }
            }
            for (DutyCalendar day : days) {
                DutyCalendar old = calendarMapper.selectOne(Wrappers.<DutyCalendar>lambdaQuery().eq(DutyCalendar::getDutyDate, day.getDutyDate()));
                if (old == null) {
                    calendarMapper.insert(day);
                } else if (Boolean.TRUE.equals(overwriteManual) || old.getManualOverride() == null || old.getManualOverride() == 0) {
                    day.setId(old.getId());
                    calendarMapper.updateById(day);
                }
            }
            log.setSyncStatus("success");
            log.setFetchedCount(days.size());
            logMapper.insert(log);
            return true;
        } catch (Exception e) {
            log.setSyncStatus("failed");
            log.setFailReason(e.getMessage());
            logMapper.insert(log);
            return false;
        }
    }

    private List<DutyCalendar> baseline(Integer yearValue) {
        List<DutyCalendar> list = new ArrayList<>();
        LocalDate date = LocalDate.of(yearValue, 1, 1);
        while (date.getYear() == yearValue) {
            DutyCalendar day = new DutyCalendar();
            day.setDutyDate(java.sql.Date.valueOf(date));
            day.setYearValue(yearValue);
            day.setDateType(isWeekend(date) ? "weekend" : "workday");
            day.setSourceType("sync");
            day.setManualOverride(0);
            list.add(day);
            date = date.plusDays(1);
        }
        return list;
    }

    private boolean isWeekend(LocalDate date) {
        return date.getDayOfWeek() == DayOfWeek.SATURDAY || date.getDayOfWeek() == DayOfWeek.SUNDAY;
    }
}
