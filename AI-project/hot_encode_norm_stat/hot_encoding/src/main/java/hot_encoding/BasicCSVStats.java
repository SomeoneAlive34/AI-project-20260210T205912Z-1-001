package hot_encoding;

import java.io.*;
import java.util.*;

public class BasicCSVStats {

    public static void main(String[] args) throws Exception {

        String csvFile = "data_personality_normalized.csv";

        BufferedReader br = new BufferedReader(new FileReader(csvFile));
        String line;

        // קריאת כותרת
        String[] headers = br.readLine().split(",");
        int cols = headers.length;

        List<double[]> data = new ArrayList<>();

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

        int rows = data.size();
        System.out.println("סה\"כ שורות: " + rows);
        System.out.println();

        for (int c = 0; c < cols; c++) {

            double min = Double.POSITIVE_INFINITY;
            double max = Double.NEGATIVE_INFINITY;
            double sum = 0;

            Set<Double> uniqueValues = new HashSet<>();

            for (double[] row : data) {
                double val = row[c];
                min = Math.min(min, val);
                max = Math.max(max, val);
                sum += val;
                uniqueValues.add(val);
            }

            double mean = sum / rows;

            double varianceSum = 0;
            for (double[] row : data) {
                varianceSum += Math.pow(row[c] - mean, 2);
            }
            double std = Math.sqrt(varianceSum / rows);

            System.out.println("עמודה: " + headers[c]);
            System.out.println("  min = " + min);
            System.out.println("  max = " + max);
            System.out.println("  mean = " + mean);
            System.out.println("  std = " + std);
            System.out.println("  unique values = " + uniqueValues.size());
            System.out.println();
        }
    }
}
