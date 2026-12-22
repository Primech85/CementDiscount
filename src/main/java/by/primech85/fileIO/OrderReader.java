package by.primech85.fileIO;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class OrderReader {
    public OrderReader() {
    }

    public List<String> readLines(String path) {
        List<String> orders = new ArrayList<>();
        String line = "";
        try (BufferedReader bre = new BufferedReader(new FileReader(path))) {
            while ((line = bre.readLine()) != null) {
                orders.add(line);
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return orders;
    }
}
