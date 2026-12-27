import java.util.HashMap;
import java.util.Map;

class Solution {
    public int maxPoints(int[][] points) {
        int n = points.length;
        if (n <= 2) {
            return n;
        }

        int maxCount = 1;

        for (int i = 0; i < n; i++) {
            Map<String, Integer> slopes = new HashMap<>();
            int localMax = 0;
            int x1 = points[i][0];
            int y1 = points[i][1];

            for (int j = i + 1; j < n; j++) {
                int dx = points[j][0] - x1;
                int dy = points[j][1] - y1;

                String key;
                if (dx == 0) {
                    key = "0,1";
                } else if (dy == 0) {
                    key = "1,0";
                } else {
                    int divisor = gcd(Math.abs(dx), Math.abs(dy));
                    dx /= divisor;
                    dy /= divisor;

                    if (dx < 0) {
                        dx = -dx;
                        dy = -dy;
                    }
                    key = dx + "," + dy;
                }

                int count = slopes.getOrDefault(key, 0) + 1;
                slopes.put(key, count);
                if (count > localMax) {
                    localMax = count;
                }
            }

            maxCount = Math.max(maxCount, localMax + 1);
        }

        return maxCount;
    }

    private int gcd(int a, int b) {
        while (b != 0) {
            int temp = a % b;
            a = b;
            b = temp;
        }
        return a;
    }
}