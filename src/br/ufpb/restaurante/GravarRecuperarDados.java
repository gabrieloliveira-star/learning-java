package br.ufpb.restaurante;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class GravarRecuperarDados {

    public List<String> archiveTextReader(String archiveName) throws IOException {
        BufferedReader reader = null;
        List<String> readText = new ArrayList<>();
        try {
            reader = new BufferedReader(new FileReader(archiveName));
            String text = null;
            do {
                text = reader.readLine();
                if (text != null) {
                    readText.add(text);
                }
            } while (text != null);
        } finally {
            if (reader != null) {
                reader.close();
            }
        }
        return readText;
    }

    public void archiveTextWritter(List<String> text, String archiveName) throws IOException {
        BufferedWriter recorder = null;
        try {
            recorder = new BufferedWriter(new FileWriter(archiveName));
            for (String line : text) {
                recorder.write(line + "\n");
            }
        } finally {
            if (recorder != null) {
                recorder.close();
            }
        }
    }
}