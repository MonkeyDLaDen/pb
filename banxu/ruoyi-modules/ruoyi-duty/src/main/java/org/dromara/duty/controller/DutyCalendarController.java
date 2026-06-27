package org.dromara.duty.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.domain.R;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.web.core.BaseController;
import org.dromara.duty.domain.DutyCalendar;
import org.dromara.duty.domain.DutyHolidaySyncLog;
import org.dromara.duty.mapper.DutyCalendarMapper;
import org.dromara.duty.mapper.DutyHolidaySyncLogMapper;
import org.dromara.duty.service.IDutyHolidayService;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/duty/calendar")
public class DutyCalendarController extends BaseController {

    private final DutyCalendarMapper calendarMapper;
    private final DutyHolidaySyncLogMapper syncLogMapper;
    private final IDutyHolidayService holidayService;

    @SaCheckPermission("duty:calendar:list")
    @GetMapping("/list")
    public TableDataInfo<DutyCalendar> list(DutyCalendar query, PageQuery pageQuery) {
        return TableDataInfo.build(calendarMapper.selectPage(pageQuery.build(), Wrappers.<DutyCalendar>lambdaQuery()
            .eq(query.getYearValue() != null, DutyCalendar::getYearValue, query.getYearValue())
            .eq(query.getDateType() != null, DutyCalendar::getDateType, query.getDateType())
            .orderByAsc(DutyCalendar::getDutyDate)));
    }

    @SaCheckPermission("duty:calendar:sync")
    @PostMapping("/sync/{yearValue}")
    public R<Void> sync(@PathVariable Integer yearValue, @RequestParam(defaultValue = "false") Boolean overwriteManual) {
        return toAjax(holidayService.syncChinaHoliday(yearValue, overwriteManual));
    }

    @SaCheckPermission("duty:calendar:edit")
    @PutMapping()
    public R<Void> edit(@RequestBody DutyCalendar data) {
        data.setSourceType("manual");
        data.setManualOverride(1);
        return toAjax(calendarMapper.updateById(data));
    }

    @SaCheckPermission("duty:calendar:list")
    @GetMapping("/syncLog")
    public TableDataInfo<DutyHolidaySyncLog> syncLog(DutyHolidaySyncLog query, PageQuery pageQuery) {
        return TableDataInfo.build(syncLogMapper.selectPage(pageQuery.build(), Wrappers.<DutyHolidaySyncLog>lambdaQuery()
            .eq(query.getYearValue() != null, DutyHolidaySyncLog::getYearValue, query.getYearValue())
            .orderByDesc(DutyHolidaySyncLog::getCreateTime)));
    }
}
