public class FindMaxValue {

    public static void main(String[] args) {

        int[] arr = {-2, -3, -12, -13, -40, -100};
        int max = arr[0];  // Start with the first element

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];  // Update max
            }
        }

        System.out.println("The maximum value in the array is: " + max);
    }
}
