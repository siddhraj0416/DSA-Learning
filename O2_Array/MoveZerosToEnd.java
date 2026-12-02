package O2_Array;

public class MoveZerosToEnd {
    public static void main(String[] args){

        int[] arr = {0, 1, 0, 3, 12};

        int prev = 0;
        int curr = 0;

        for(int i = 0; i < arr.length; i++){

            if(arr[i] == 0){
                curr++;
                continue;
            }else if(arr[i] != 0){

                int temp = arr[prev];
                arr[prev] = arr[curr];
                arr[curr] = temp;
                prev++;
                curr++;
            }
        }

        for(int i = 0; i<arr.length; i++){
            System.out.println(arr[i]);
        }

    }
}
