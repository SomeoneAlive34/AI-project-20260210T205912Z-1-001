package hot_encoding;

import java.io.*;
import java.util.*;

public class OneHotEncoderCSV {

    public static void main(String[] args) throws Exception {

        String inputCsv = "hot_encoding/only_personality.csv"; // הקובץ המקורי
        String outputCsv = "data_encoded_personality.csv"; // הקובץ אחרי one-hot
        // 1. קריאה של כל הנתונים
        List<String[]> rows = new ArrayList<>();
        BufferedReader br = new BufferedReader(new FileReader(inputCsv));
        String headerLine = br.readLine();
        String[] headers = headerLine.split(",");
        rows.add(headers);

        String line;
        while ((line = br.readLine()) != null) {
            rows.add(line.split(","));
        }
        br.close();

        int numCols = headers.length;

        // 2. זיהוי עמודות קטגוריאליות (כלומר מכילות מחרוזות שונות)
        Set<String>[] uniqueValues = new Set[numCols];
        boolean[] isCategorical = new boolean[numCols];
        for (int i = 0; i < numCols; i++) {
            uniqueValues[i] = new LinkedHashSet<>();
        }

        for (int r = 1; r < rows.size(); r++) {
            String[] row = rows.get(r);
            for (int c = 0; c < numCols; c++) {
                uniqueValues[c].add(row[c]);
            }
        }

        for (int c = 0; c < numCols; c++) {
            boolean numeric = true;
            for (String val : uniqueValues[c]) {
                try {
                    Double.parseDouble(val);
                } catch (NumberFormatException e) {
                    numeric = false;
                    break;
                }
            }
            isCategorical[c] = !numeric && uniqueValues[c].size() > 1; // categorical אם מחרוזות שונות
        }

        // 3. כתיבת הקובץ החדש עם One-Hot
        BufferedWriter bw = new BufferedWriter(new FileWriter(outputCsv));

        // כתיבת כותרות חדשות
        List<String> newHeaders = new ArrayList<>();
        for (int c = 0; c < numCols; c++) {
            if (isCategorical[c]) {
                for (String val : uniqueValues[c]) {
                    newHeaders.add(headers[c] + "_" + val);
                }
            } else {
                newHeaders.add(headers[c]);
            }
        }
        bw.write(String.join(",", newHeaders));
        bw.newLine();

        // כתיבת הנתונים
        for (int r = 1; r < rows.size(); r++) {
            String[] row = rows.get(r);
            List<String> newRow = new ArrayList<>();
            for (int c = 0; c < numCols; c++) {
                if (isCategorical[c]) {
                    for (String val : uniqueValues[c]) {
                        newRow.add(row[c].equals(val) ? "1" : "0");
                    }
                } else {
                    newRow.add(row[c]);
                }
            }
            bw.write(String.join(",", newRow));
            bw.newLine();
        }

        bw.close();
        System.out.println("One-Hot Encoding הושלם! נשמר ב-" + outputCsv);
    }
}

