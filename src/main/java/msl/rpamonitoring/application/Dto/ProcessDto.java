package msl.rpamonitoring.application.Dto;

import lombok.Data;

@Data
public class ProcessDto {
    private String processName;
    private int executionTime;
    private boolean isActive;
}
