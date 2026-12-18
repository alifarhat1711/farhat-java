public class Task3 {
    public static void main(String[] args) {

        int[] numbers = {5, 8, 12, 15, 20, 21, 30};

        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] % 3 == 0) {
                System.out.println(numbers[i]);
            }
        }
    }
}