package ru.netology.stats;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StatsServiceTest {

    long[] sales = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};

    @Test
    void calculateSum() {
        StatsService service = new StatsService();
        long actual = service.calculateSum(sales);
        long expected = 180;
        assertEquals(expected, actual);
    }

    @Test
    void calculateAverage() {
        StatsService service = new StatsService();
        double actual = service.calculateAverage(sales);
        double expected = 15;
        assertEquals(expected, actual);
    }

    @Test
    void findMaxMonth() {
        StatsService service = new StatsService();
        int actual = service.findMaxMonth(sales);
        int expected = 8;
        assertEquals(expected, actual);
    }

    @Test
    void findMinMonth() {
        StatsService service = new StatsService();
        int actual = service.findMinMonth(sales);
        int expected = 9;
        assertEquals(expected, actual);
    }

    @Test
    void countBelowAverage() {
        StatsService service = new StatsService();
        int actual = service.countBelowAverage(sales);
        int expected = 5;
        assertEquals(expected, actual);
    }

    @Test
    void countAboveAverage() {
        StatsService service = new StatsService();
        int actual = service.countAboveAverage(sales);
        int expected = 5;
        assertEquals(expected, actual);
    }
}
