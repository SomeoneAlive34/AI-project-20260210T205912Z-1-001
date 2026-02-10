package hot_encoding;

import java.io.*;
import java.util.*;

public class NormalizeCSV {

    public static void main(String[] args) throws Exception {

        String inputCsv = "data_encoded_personality.csv";
        String outputCsv = "data_personality_normalized.csv";

        List<double[]> data = new ArrayList<>();
        List<String> headers = new ArrayList<>();

        BufferedReader br = new BufferedReader(new FileReader(inputCsv));
        String line;

        // קריאת כותרת
        line = br.readLine();
        headers = Arrays.asList(line.split(","));
        int cols = headers.size();

        // קריאת הנתונים
        while ((line = br.readLine()) != null) {
            String[] parts = line.split(",");
            double[] row = new double[cols];
            for (int i = 0; i < cols; i++) {
                row[i] = Double.parseDouble(parts[i]);
            }
            data.add(row);
        }
        br.close();

        // חישוב min ו-max לכל עמודה
        double[] min = new double[cols];
        double[] max = new double[cols];
        Arrays.fill(min, Double.POSITIVE_INFINITY);
        Arrays.fill(max, Double.NEGATIVE_INFINITY);

        for (double[] row : data) {
            for (int i = 0; i < cols; i++) {
                min[i] = Math.min(min[i], row[i]);
                max[i] = Math.max(max[i], row[i]);
            }
        }

        // כתיבה לקובץ מנורמל
        BufferedWriter bw = new BufferedWriter(new FileWriter(outputCsv));
        bw.write(String.join(",", headers));
        bw.newLine();

        for (double[] row : data) {
            List<String> normalizedRow = new ArrayList<>();
            for (int i = 0; i < cols; i++) {
                if (max[i] == min[i]) {
                    normalizedRow.add("0"); // עמודה קבועה
                } else {
                    double norm = (row[i] - min[i]) / (max[i] - min[i]);
                    normalizedRow.add(String.valueOf(norm));
                }
            }
            bw.write(String.join(",", normalizedRow));
            bw.newLine();
        }

        bw.close();
        System.out.println("Normalization completed → " + outputCsv);
    }
}
