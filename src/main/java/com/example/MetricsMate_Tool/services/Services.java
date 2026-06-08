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

}
