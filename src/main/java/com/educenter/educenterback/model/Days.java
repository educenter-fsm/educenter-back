package com.educenter.educenterback.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Data
@Builder
public class Days {
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy,MM,dd")
    private LocalDate today;
    private boolean isWorkedDay;
    private boolean isFreeDay;
    private boolean isWeekend;
}

