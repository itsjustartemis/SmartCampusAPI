package com.smartcampus.smartcampusapi;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class DataStore {
    public static final Map<String, Room> rooms = new LinkedHashMap<>();
    public static final Map<String, Sensor> sensors = new LinkedHashMap<>();
    public static final Map<String, List<SensorReading>> readings = new LinkedHashMap<>();
}