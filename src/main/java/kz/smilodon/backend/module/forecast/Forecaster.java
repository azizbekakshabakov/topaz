package kz.smilodon.backend.module.forecast;

import java.util.List;

public interface Forecaster {

    List<Long> forecast(List<Long> values, int periods);

}
