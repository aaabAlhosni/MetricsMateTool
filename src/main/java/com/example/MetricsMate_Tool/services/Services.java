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

}
