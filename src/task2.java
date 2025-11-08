public class task2 {

    public static void main(String[] args) {
        int[] values = {23, 12, 13, 17, 23, 19};
        for (int i = 0; i < values.length - 1; i++) {
            for (int j = i; j < values.length - 1; j++) {
                if (values[j] > values[j + 1]) {
                    int t = values[j];
                    values[j] = values[j + 1];
                    values[j + 1] = t;
                }
            }
        }
        for (int i : values) {
            System.out.println(i);
        }

    }
}
