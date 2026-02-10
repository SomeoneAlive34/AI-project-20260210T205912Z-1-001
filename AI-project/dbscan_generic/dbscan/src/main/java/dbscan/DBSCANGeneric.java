package dbscan;

import smile.clustering.OPTICS; // This provides the clustering logic
import weka.core.Instances;
import weka.core.converters.ConverterUtils.DataSource;
import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

public class DBSCANGeneric {

    public static void main(String[] args) throws Exception {
        // 1. טעינת נתונים
        DataSource source = new DataSource("data_personality_normalized.csv");
        Instances data = source.getDataSet();

        // 2. המרה למערך דו-מימדי
        double[][] dataArray = new double[data.numInstances()][data.numAttributes()];
        for (int i = 0; i < data.numInstances(); i++) {
            dataArray[i] = data.instance(i).toDoubleArray();
        }

        // 3. הרצת OPTICS
        int minPts = 5;
        double range = 1.0;

        // FIX: In Smile 3.x, fit() returns an OPTICS object.
        // Note the lowercase 'o' for the variable name.
        smile.clustering.OPTICS opticsModel = smile.clustering.OPTICS.fit(dataArray, minPts, range);

        // 4. קבלת התוצאות
        // The labels are in the '.y' field of the resulting object.
        int[] labels = opticsModel.y;

        printSummary(labels);
    }

    private static void printSummary(int[] labels) {
        Map<Integer, Long> summary = Arrays.stream(labels)
                .boxed()
                .collect(Collectors.groupingBy(s -> s, Collectors.counting()));

        System.out.println("--- תוצאות אשכולות ---");
        summary.forEach((id, count) -> {
            // In Smile, -1 usually represents noise/outliers
            String name = (id == -1) ? "רעש (Noise)" : "אשכול " + id;
            System.out.println(name + ": " + count);
        });
    }
}