package org.example;

import java.io.File;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Optional;
import java.util.Scanner;

import javax.swing.JFileChooser;

public class App {
    public static void main(String[] args) {
        try {
            new App().run();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void run() throws Exception {
        Optional<File> oFile = getFile();
        if (oFile.isEmpty()) {
            System.out.println("No file selected, exiting.");
            return;
        }

        File file = oFile.get();
        String text = new String(Files.readAllBytes(file.toPath()));
        text = text.replaceAll("\r\n", "\r");
        text = text.replaceAll("\r", System.lineSeparator());
        try (Scanner input = new Scanner(text)) {
            String blocks = cleanLine(input.nextLine()).replace("##BLOCKS= ", "");
            int numBlocks = Integer.parseInt(blocks);
            for (int i = 0; i < numBlocks; i++) {
                String plate = cleanLine(input.nextLine());
                String address = cleanLine(input.nextLine());
                ArrayList<String> lines = new ArrayList<>();
                while (true) {
                    String line = cleanLine(input.nextLine());
                    if (line == null)
                        continue;
                    if (line.equals("~End"))
                        break;
                    lines.add(line);
                }

                ComponentParser parser = new ComponentParser(address, lines.toArray(new String[0]), i);
                parser.parse();
            }
        }
    }

    private static String cleanLine(String line) {
        line = line.trim();

        if (line.isEmpty() || line.isBlank())
            return null;
        return line;
    }

    private Optional<File> getFile() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setFileSelectionMode(JFileChooser.FILES_ONLY);
        fileChooser.setCurrentDirectory(new File("."));

        int result = fileChooser.showOpenDialog(null);
        if (result == JFileChooser.APPROVE_OPTION) {
            return Optional.ofNullable(fileChooser.getSelectedFile());
        }
        return Optional.empty();
    }

}
