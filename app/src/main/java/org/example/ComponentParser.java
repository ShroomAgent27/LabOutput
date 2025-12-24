package org.example;

import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Optional;

public class ComponentParser {
    private final int blockId;
    private final String[] values;
    private final ArrayList<Address> addresses;
    private final int cols;
    private final int rows;
    private boolean alreadyCalled;

    public ComponentParser(String addresses, String[] values, int blockid) {
        this.blockId = blockid;
        this.values = values;
        this.addresses = new ArrayList<>();
        this.alreadyCalled = false;

        ArrayList<String> addrs = new ArrayList<>(Arrays.asList(addresses.split("\t")));

        for (int i = 0; i < addrs.size(); i++) {
            Optional<Address> oaddr = Address.fromString(addrs.get(i));
            if (oaddr.isPresent()) {
                this.addresses.add(oaddr.get());
            }
        }
        this.cols = Utility.getMaxCols(this.addresses);
        this.rows = Utility.getMaxRows(this.addresses);
    }



    public void parse() {
        if (alreadyCalled) {
            throw new IllegalStateException("parse() can only be called once per ComponentParser instance.");
        }
        this.alreadyCalled = true;
        String result = this.parseToString();
        Optional<PrintWriter> opw = Utility.getPrintWriter(fileName());
        if(opw.isPresent()) {
            try(PrintWriter pw = opw.get()) {
                pw.write(result);
            }
        }
    }

    private String fileName() {
        return "output-" + this.blockId + ".txt";
    }

    private String parseToString() {
        StringBuilder sb = new StringBuilder();

        for(var line : this.values) {
            PlateBlockLine pbl = new PlateBlockLine(line);
            sb.append("Temp: ").append(pbl.Temperature).append(" Time: ").append(pbl.Time).append(System.lineSeparator());
            ArrayList<Point> points = toPoints(pbl.Values);
            String[][] output = new String[this.cols][this.rows];

            for(Point p : points) {
                output[p.address.column - 1][p.address.row - 1] = p.value;
            }

            for(int r = 0; r < this.rows; r++) {
                for(int c = 0; c < this.cols; c++) {
                    if(c > 0) {
                        sb.append("\t");
                    }
                    if(output[c][r] != null) {
                        sb.append(output[c][r]);
                    }
                }

                sb.append(System.lineSeparator());
            }

            sb.append(System.lineSeparator());
            sb.append(System.lineSeparator());
        }

        return sb.toString();
    }

    private ArrayList<Point> toPoints(ArrayList<String> strings) {
        ArrayList<Point> points = new ArrayList<>();
        if(strings.size() != this.addresses.size()) {
            throw new IllegalArgumentException("Number of values does not match number of addresses.");
        }
        for(int i = 0; i < strings.size(); i++) {
            points.add(new Point(this.addresses.get(i), strings.get(i)));
        }

        return points;
    }



}
