public class TestStatistics {
    public static void main(String[] args) {

        int [] scores = {70, 90, 40, 80, 90, 60, 80, 40, 75, 85};

        int total = 0;
        int min = scores[0];
        int max = scores[0];

        for (int i = 0; i < scores.length; i++) {
            total += scores[i];

            if (scores[i] > max) {
                max = scores[i];
            }
            if (scores[i] < min) {
                min = scores[i];
            }
        }

        double average = (double) total / scores.length;
        System.out.println(average);
        System.out.println(max);
        System.out.println(min);
    }
}
