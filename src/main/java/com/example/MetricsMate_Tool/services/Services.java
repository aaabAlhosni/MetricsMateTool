package com.example.MetricsMate_Tool.services;

import com.example.MetricsMate_Tool.module.Module;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Set;

@Service
public class Services {

    private static final Set<String> TEMPERATURE_UNITS =
            Set.of("CELSIUS", "FAHRENHEIT", "KELVIN");

    private static final Set<String> LENGTH_UNITS =
            Set.of("METER", "KILOMETER", "MILE", "FOOT", "INCH", "CENTIMETER", "YARD");

    private static final Set<String> WEIGHT_UNITS =
            Set.of("KILOGRAM", "GRAM", "POUND", "OUNCE", "TON");

    private static final Set<String> VOLUME_UNITS =
            Set.of("LITER", "MILLILITER", "GALLON", "CUP", "FLUID_OUNCE", "QUART", "PINT");

    private static final Map<String, Double> TO_METER = Map.of(
            "METER",      1.0,
            "KILOMETER",  1000.0,
            "MILE",       1609.344,
            "FOOT",       0.3048,
            "INCH",       0.0254,
            "CENTIMETER", 0.01,
            "YARD",       0.9144
    );

    private static final Map<String, Double> TO_KILOGRAM = Map.of(
            "KILOGRAM", 1.0,
            "GRAM",     0.001,
            "POUND",    0.45359237,
            "OUNCE",    0.028349523,
            "TON",      1000.0
    );

    private static final Map<String, Double> TO_LITER = Map.of(
            "LITER",       1.0,
            "MILLILITER",  0.001,
            "GALLON",      3.785411784,
            "CUP",         0.2365882,
            "FLUID_OUNCE", 0.029573529,
            "QUART",       0.946352946,
            "PINT",        0.473176473
    );

    public Module convert(Module input) {
        String from = input.getMetricsType().toUpperCase().trim();
        String to   = input.getConvertedMetricType().toUpperCase().trim();
        double val  = input.getMetricsValue();

        double result;
        if (TEMPERATURE_UNITS.contains(from)) {
            result = convertTemperature(from, to, val);
        } else if (LENGTH_UNITS.contains(from)) {
            result = convertLength(from, to, val);
        } else if (WEIGHT_UNITS.contains(from)) {
            result = convertWeight(from, to, val);
        } else if (VOLUME_UNITS.contains(from)) {
            result = convertVolume(from, to, val);
        } else {
            throw new IllegalArgumentException(
                "Unknown metricsType: '" + input.getMetricsType() + "'. " +
                "Supported: CELSIUS, FAHRENHEIT, KELVIN, METER, KILOMETER, MILE, FOOT, " +
                "INCH, CENTIMETER, YARD, KILOGRAM, GRAM, POUND, OUNCE, TON, " +
                "LITER, MILLILITER, GALLON, CUP, FLUID_OUNCE, QUART, PINT."
            );
        }

        input.setConvertedValue(result);
        return input;
    }

    private double convertTemperature(String from, String to, double value) {
        double celsius;
        switch (from) {
            case "FAHRENHEIT": celsius = (value - 32) * 5.0 / 9.0; break;
            case "KELVIN":     celsius = value - 273.15;            break;
            default:           celsius = value;
        }
        switch (to) {
            case "FAHRENHEIT": return celsius * 9.0 / 5.0 + 32;
            case "KELVIN":     return celsius + 273.15;
            default:           return celsius;
        }
    }

    private double convertLength(String from, String to, double value) {
        if (!TO_METER.containsKey(from))
            throw new IllegalArgumentException("Unknown length unit: " + from);
        if (!TO_METER.containsKey(to))
            throw new IllegalArgumentException("Unknown length unit: " + to);
        return value * TO_METER.get(from) / TO_METER.get(to);
    }

    private double convertWeight(String from, String to, double value) {
        if (!TO_KILOGRAM.containsKey(from))
            throw new IllegalArgumentException("Unknown weight unit: " + from);
        if (!TO_KILOGRAM.containsKey(to))
            throw new IllegalArgumentException("Unknown weight unit: " + to);
        return value * TO_KILOGRAM.get(from) / TO_KILOGRAM.get(to);
    }

    private double convertVolume(String from, String to, double value) {
        if (!TO_LITER.containsKey(from))
            throw new IllegalArgumentException("Unknown volume unit: " + from);
        if (!TO_LITER.containsKey(to))
            throw new IllegalArgumentException("Unknown volume unit: " + to);
        return value * TO_LITER.get(from) / TO_LITER.get(to);
    }

}
