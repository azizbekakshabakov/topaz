package kz.smilodon.backend.module.forecast;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class HoltForecasterTest {

    Forecaster forecaster = new HoltForecaster();

    @Test
    public void testForecast() {
        List<Long> values = List.of(150L, 215L, 255L);

        List<Long> futureValues = forecaster.forecast( values, 5 );

        System.out.printf("futureValues: %s", futureValues);

        assertEquals(5, futureValues.size());

        // check algorithm sanity
        assertTrue( isFutureValuesGreaterThanPresent(values, futureValues) );
    }
    private static boolean isFutureValuesGreaterThanPresent(List<Long> values, List<Long> futureValues) {
        long maxValue = values.stream().max(Long::compareTo).orElseThrow();
        long minFutureValue = futureValues.stream().min(Long::compareTo).orElseThrow();

        return maxValue < minFutureValue;
    }

}