package O1_Big_O_Notation;

public class FindMaximum {
    public static void main(String[] args) {
        int[] arr = {10, 50, 20, 90, 30};

        int maximum = arr[0];

        for (int i = 1; i < arr.length; i++) {

            if (maximum < arr[i]) {
                maximum = arr[i];
            }
        }

        System.out.println("Maximum :" + maximum);
    }
}