package org.example;

import java.util.Optional;

public class Address {
    String value;
    int column;
    int row;

    private Address(String cell) throws NumberFormatException {
        this.value = cell;
        if (cell == null || cell.isEmpty()) {
            return;
        }
        StringBuilder colPart = new StringBuilder();
        StringBuilder rowPart = new StringBuilder();

        for (char ch : cell.toCharArray()) {
            if (Character.isLetter(ch)) {
                colPart.append(Character.toUpperCase(ch));
            } else if (Character.isDigit(ch)) {
                rowPart.append(ch);
            }
        }

        int column = 0;
        for (int i = 0; i < colPart.length(); i++) {
            column *= 26;
            column += colPart.charAt(i) - 'A' + 1;
        }

        int row = Integer.parseInt(rowPart.toString());

        this.row = column;
        this.column = row;

    }

    public static Optional<Address> fromString(String cell) {
        if (cell == null || cell.isEmpty()) {
            return Optional.empty();
        }
        try {
        return Optional.of(new Address(cell));
        } catch (Exception e) {
            return Optional.empty();
        }
    }
}