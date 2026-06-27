package org.dromara.duty.snailjob;

import lombok.RequiredArgsConstructor;
import org.dromara.duty.service.IDutyHolidayService;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@RequiredArgsConstructor
@Component
public class DutyHolidaySyncTask {

    private final IDutyHolidayService holidayService;

    /**
     * SnailJob can call this method yearly or manually to warm next year's
     * China mainland holiday cache.
     */
    public void syncNextYear() {
        holidayService.syncChinaHoliday(LocalDate.now().plusYears(1).getYear(), false);
    }

    public void syncCurrentYear() {
        holidayService.syncChinaHoliday(LocalDate.now().getYear(), false);
    }
}
