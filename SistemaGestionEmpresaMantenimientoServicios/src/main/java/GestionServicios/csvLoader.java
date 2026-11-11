package GestionServicios;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class csvLoader extends Loader {

    public void Load(String filePath) throws IOException {
        ArrayList<String[]> rows = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] row = validateRow(line.split(",", -1));
                if (row == null) {
                    continue;
                }
                rows.add(row);
            }
        }

        this.data = rows;
    }
}
