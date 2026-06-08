package com.example.MetricsMate_Tool.services;

import com.example.MetricsMate_Tool.module.Module;
import org.springframework.stereotype.Service;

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

}
