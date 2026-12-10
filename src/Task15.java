import java.util.*;
import java.io.*;

public class Task15 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        long[][] points = new long[n][2];

        for (int i = 0; i < n; i++) {
            while (!st.hasMoreTokens()) {
                st = new StringTokenizer(br.readLine());
            }
            points[i][0] = Long.parseLong(st.nextToken());
            points[i][1] = i + 1;
        }

        Arrays.sort(points, Comparator.comparingLong(a -> a[0]));

        long minDistance = Long.MAX_VALUE;
        long idx1 = -1;
        long idx2 = -1;

        for (int i = 0; i < n - 1; i++) {
            long currentDistance = points[i + 1][0] - points[i][0];

            if (currentDistance < minDistance) {
                minDistance = currentDistance;
                idx1 = points[i][1];
                idx2 = points[i + 1][1];
            }
        }

        System.out.println(minDistance);
        System.out.println(idx1 + " " + idx2);
    }
}
