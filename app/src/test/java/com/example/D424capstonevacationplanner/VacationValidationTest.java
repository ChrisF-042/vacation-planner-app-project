package com.example.D424capstonevacationplanner;

import org.junit.Test;
import static org.junit.Assert.*;

import java.text.SimpleDateFormat;
import java.util.Date;

public class VacationValidationTest {

    @Test
    public void testEndDateBeforeStartDate() throws Exception {

        SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yy");

        Date start = sdf.parse("03/20/26");
        Date end = sdf.parse("03/15/26");

        boolean valid = !end.before(start);

        assertFalse(valid);
    }

    @Test
    public void testValidVacationDates() throws Exception {

        SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yy");

        Date start = sdf.parse("03/20/26");
        Date end = sdf.parse("03/25/26");

        boolean valid = !end.before(start);

        assertTrue(valid);
    }
}