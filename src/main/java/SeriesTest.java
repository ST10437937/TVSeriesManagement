package com.newapp.tvseriesmanagement;

public class SeriesTest {
    
    public static void main(String[] args) {
        try {
            testSearchSeries();
            testSearchSeries_SeriesNotFound();
            testUpdateSeries();
            testDeleteSeries();
            testSeriesAgeRestriction_AgeValid();
            testSeriesAgeRestriction_SeriesAgeInvalid();
            System.out.println(" ALL TESTS PASSED!");
        } catch (Exception e) {
            System.out.println(" TEST FAILED: " + e.getMessage());
        }
    }
    
    public static void testSearchSeries() {
        Series series = new Series();
        series.getSeriesList().add(new SeriesModel("101", "Extreme Sports", "12", "10"));
        
        SeriesModel foundSeries = series.findSeriesById("101");
        if (foundSeries == null) throw new RuntimeException("Series should be found");
        if (!"Extreme Sports".equals(foundSeries.seriesName)) 
            throw new RuntimeException("Series name should match");
        System.out.println(" testSearchSeries passed");
    }

    public static void testSearchSeries_SeriesNotFound() {
        Series series = new Series();
        series.getSeriesList().add(new SeriesModel("101", "Extreme Sports", "12", "10"));
        
        SeriesModel foundSeries = series.findSeriesById("999");
        if (foundSeries != null) throw new RuntimeException("Series should not be found");
        System.out.println("testSearchSeries_SeriesNotFound passed");
    }

    public static void testUpdateSeries() {
        Series series = new Series();
        series.getSeriesList().add(new SeriesModel("101", "Extreme Sports", "12", "10"));
        
        SeriesModel seriesToUpdate = series.findSeriesById("101");
        seriesToUpdate.seriesName = "Extreme Sports 2025";
        
        if (!"Extreme Sports 2025".equals(seriesToUpdate.seriesName)) 
            throw new RuntimeException("Series name should be updated");
        System.out.println(" testUpdateSeries passed");
    }

    public static void testDeleteSeries() {
        Series series = new Series();
        series.getSeriesList().add(new SeriesModel("101", "Extreme Sports", "12", "10"));
        
        int initialSize = series.getSeriesCount();
        SeriesModel seriesToDelete = series.findSeriesById("101");
        
        if (seriesToDelete != null) {
            series.getSeriesList().remove(seriesToDelete);
        }
        
        if (series.getSeriesCount() != initialSize - 1) 
            throw new RuntimeException("Series count should decrease by 1");
        System.out.println(" testDeleteSeries passed");
    }

    public static void testSeriesAgeRestriction_AgeValid() {
        Series series = new Series();
        if (!series.validateAge("5")) throw new RuntimeException("Age 5 should be valid");
        if (!series.validateAge("12")) throw new RuntimeException("Age 12 should be valid");
        if (!series.validateAge("18")) throw new RuntimeException("Age 18 should be valid");
        System.out.println(" testSeriesAgeRestriction_AgeValid passed");
    }

    public static void testSeriesAgeRestriction_SeriesAgeInvalid() {
        Series series = new Series();
        if (series.validateAge("1")) throw new RuntimeException("Age 1 should be invalid");
        if (series.validateAge("19")) throw new RuntimeException("Age 19 should be invalid");
        if (series.validateAge("abc")) throw new RuntimeException("Non-numeric should be invalid");
        System.out.println(" testSeriesAgeRestriction_SeriesAgeInvalid passed");
    }
}
