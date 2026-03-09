package kz.smilodon.backend.enume;

import lombok.Getter;

public enum DateDetail {

    MONTH("month"),
    WEEK("week"),
    DAY("day");

    @Getter
    private final String jpaName;

    DateDetail(String jpaName) {
        this.jpaName = jpaName;
    }
}
