package org.example;

import java.util.ArrayList;
import java.util.Arrays;

public class PlateBlockLine {
    public final String Time;
    public final String Temperature;
    public final ArrayList<String> Values;


    public PlateBlockLine(String line) throws IllegalArgumentException {
        ArrayList<String> parts = new ArrayList<>(Arrays.asList(line.split("\t")));

        
        this.Time = parts.remove(0);
        this.Temperature = parts.remove(0);
        this.Values = parts;
    }
}
