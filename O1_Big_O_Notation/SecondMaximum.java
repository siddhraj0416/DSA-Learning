package O1_Big_O_Notation;

public class SecondMaximum {
    public static void main(String[] args) {

        int[] arr = {-10, -50, -20, -90};

        if (arr.length < 2) {
            System.out.println("Second maximum not found!");
            return;
        }

        int maximum = arr[0];
        int smaximum = 0;
        boolean found = false;

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] > maximum) {
                smaximum = maximum;
                maximum = arr[i];
                found = true;

            } else if (arr[i] < maximum) {

                if (!found || arr[i] > smaximum) {
                    smaximum = arr[i];
                    found = true;
                }
            }
        }

        if (found) {
            System.out.println("Second Maximum: " + smaximum);
        } else {
            System.out.println("Second maximum not found!");
        }
    }
}
