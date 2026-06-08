package com.example.MetricsMate_Tool.module;

public class Module {

    private String metricsType;
    private String convertedMetricType;
    private double metricsValue;
    private double convertedValue;

    public Module() {}

    public Module(String metricsType, String convertedMetricType,
                  double metricsValue, double convertedValue) {
        this.metricsType = metricsType;
        this.convertedMetricType = convertedMetricType;
        this.metricsValue = metricsValue;
        this.convertedValue = convertedValue;
    }

}
