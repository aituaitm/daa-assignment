package com.akbota.daa1.metrics;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class CsvWriter {
    private final Path file;

    public CsvWriter(Path file) {
        this.file = file;
    }

    public void append(String line) {
        try {
            boolean exists = Files.exists(file);
            try (FileWriter fw = new FileWriter(file.toFile(), true)) {
                if (!exists) fw.write("algo,n,ms,comparisons,maxDepth\n");
                fw.write(line);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
