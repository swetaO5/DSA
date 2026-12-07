class Solution {
    public boolean validSquare(int[] p1, int[] p2, int[] p3, int[] p4) {
        int[] points = {p1[0], p1[1], p2[0], p2[1],
                        p3[0], p3[1], p4[0], p4[1]};
        long[] distances = new long[6];
        int index = 0;
        for (int i = 0; i < 4; i++) {
            for (int j = i + 1; j < 4; j++) {
                long dx = (long) points[2 * i] - points[2 * j];
                long dy = (long) points[2 * i + 1] - points[2 * j + 1];
                distances[index++] = dx * dx + dy * dy;
            }
        }
        Arrays.sort(distances);
        return distances[0] > 0
                && distances[0] == distances[1]
                && distances[1] == distances[2]
                && distances[2] == distances[3]
                && distances[4] == distances[5]
                && distances[4] == 2 * distances[0];
    }
}