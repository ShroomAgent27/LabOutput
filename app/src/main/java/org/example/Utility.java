package org.example;

import java.io.PrintWriter;
import java.util.Optional;

public class Utility {
    private Utility() {
    }

    public static int getMaxCols(Iterable<Address> addresses) {
        int maxCol = 0;
        for (Address addr : addresses) {
            if (addr.column > maxCol) {
                maxCol = addr.column;
            }
        }
        return maxCol;
    }

    public static int getMaxRows(Iterable<Address> addresses) {
        int maxRow = 0;
        for (Address addr : addresses) {
            if (addr.row > maxRow) {
                maxRow = addr.row;
            }
        }
        return maxRow;
    }

    public static Optional<PrintWriter> getPrintWriter(String fileName) {
        try {
            return Optional.of(new PrintWriter(fileName));
        } catch (Exception e) {
            e.printStackTrace();
            System.err.flush();
            return Optional.empty();
        }
    }
}
