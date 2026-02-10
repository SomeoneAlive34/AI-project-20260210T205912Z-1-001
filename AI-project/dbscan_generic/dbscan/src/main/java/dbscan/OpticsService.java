package dbscan;

import smile.clustering.OPTICS;
import weka.core.Instances;
import weka.core.converters.ConverterUtils.DataSource;
import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

public class OpticsService {

    public static void main(String[] args) throws Exception {
        // 1. טעינת נתונים
        DataSource source = new DataSource("data_personality_normalized.csv");
        Instances data = source.getDataSet();

        // 2. המרה למערך דו-מימדי
        double[][] dataArray = new double[data.numInstances()][data.numAttributes()];
        for (int i = 0; i < data.numInstances(); i++) {
            dataArray[i] = data.instance(i).toDoubleArray();
        }

        // 3. הרצת OPTICS (סינטקס מעודכן לגרסה 5.1.0)
        // פרמטרים: minPts, range (epsilon), data
        int minPts = 5;
        double range = 1.0;

        // בגרסה 5.x משתמשים ב-fit במקום ב-new
        OPTICS optics = OPTICS.fit(dataArray, minPts, range);

        // 4. קבלת התוצאות
        // בגרסה המודרנית התוויות נמצאות בשדה y
        int[] labels = optics.y;

        // הדפסה
        printSummary(labels);
    }

    private static void printSummary(int[] labels) {
        Map<Integer, Long> summary = Arrays.stream(labels)
                .boxed()
                .collect(Collectors.groupingBy(s -> s, Collectors.counting()));

        System.out.println("--- תוצאות אשכולות ---");
        summary.forEach((id, count) -> {
            // ב-SMILE המודרני, אאוטליירים/רעש מסומנים בדרך כלל ב-OUTLIER (-1)
            String name = (id == -1) ? "רעש (Noise)" : "אשכול " + id;
            System.out.println(name + ": " + count);
        });
    }
}