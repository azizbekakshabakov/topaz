package kz.smilodon.backend.module.forecast;

import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
public class HoltForecaster implements Forecaster {

    private static final double ALPHA = 0.9D;
    private static final double BETA = 0.2D;

    @Override
    public List<Long> forecast(List<Long> values, int periods) {
        int n = values.size();

        double level = values.getFirst();
        double trend = values.get(1) - values.getFirst();

        for (int t = 1; t < n; t++) {

            double prevLevel = level;

            level = ALPHA * values.get(t) +
                    (1 - ALPHA) * (level + trend);

            trend = BETA * (level - prevLevel) +
                    (1 - BETA) * trend;
        }

        long[] result = new long[periods];

        for (int m = 1; m <= periods; m++) {
            long forecastValue = (long) (level + m * trend);
            result[m - 1] = Math.max(0, forecastValue);
        }

        return Arrays.stream(result)
                .boxed()
                .toList();
    }

}
