package dbscan;

import org.apache.commons.math3.ml.clustering.DBSCANClusterer;
import org.apache.commons.math3.ml.clustering.DoublePoint;
import org.apache.commons.math3.ml.clustering.Cluster;

import java.util.ArrayList;
import java.util.List;
import java.io.BufferedReader;
import java.io.FileReader;

public class dbscanExample {
    public static void main(String[] args) throws Exception {
        List<DoublePoint> points = new ArrayList<>();
        BufferedReader br = new BufferedReader(new FileReader("data.csv"));
        br.readLine(); // skip header
        String line;
        while ((line = br.readLine()) != null) {
            String[] parts = line.split(",");
            double x = Double.parseDouble(parts[0]);
            double y = Double.parseDouble(parts[1]);
            points.add(new DoublePoint(new double[]{x, y}));
        }
        br.close();

        DBSCANClusterer<DoublePoint> dbscan = new DBSCANClusterer<>(5.9, 2);
        List<Cluster<DoublePoint>> clusters = dbscan.cluster(points);

        System.out.println("מספר אשכולות: " + clusters.size());
        for (int i = 0; i < clusters.size(); i++) {
            System.out.println("אשכול " + (i+1) + ": " + clusters.get(i).getPoints().size() + " נקודות");
        }
        
        System.out.println("נקודות שנקראו:");
        for (DoublePoint p : points) {
            System.out.println(p.getPoint()[0] + ", " + p.getPoint()[1]);
        }

    }
}


