package com.techacademy;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.util.Locale;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class KadaiFirstController {


    @GetMapping("/dayofweek/{yyyymmdd}")
    public String getDayOfWeek(@PathVariable("yyyymmdd") String yyyymmdd) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd");
        LocalDate date = LocalDate.parse(yyyymmdd, formatter);
        String dayOfWeek = date.getDayOfWeek().getDisplayName(TextStyle.FULL, Locale.ENGLISH);

        return dayOfWeek;
    }

    @GetMapping("/plus/{val1}/{val2}")
    public String calcPlus(@PathVariable("val1") int val1, @PathVariable("val2") int val2) {
        int res = 0;
        res = val1 + val2;
        return String.valueOf(res);
    }

    @GetMapping("/minus/{val1}/{val2}")
    public String calcMinus(@PathVariable("val1") int val1, @PathVariable("val2") int val2) {
        int res = 0;
        res = val1 - val2;
        return String.valueOf(res);
    }

    @GetMapping("/times/{val1}/{val2}")
    public String calcTimes(@PathVariable("val1") int val1, @PathVariable("val2") int val2) {
        int res = 0;
        res = val1 * val2;
        return String.valueOf(res);
    }

    @GetMapping("/divide/{val1}/{val2}")
    public String calcDivide(@PathVariable("val1") int val1, @PathVariable("val2") int val2) {
        int res = 0;
        res = val1 / val2;
        return String.valueOf(res);
    }

}
