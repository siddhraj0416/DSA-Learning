package O2_Array;

public class RRotateArrByOneP {
    public static void main(String[] args){

        int[] arr = {10, 20, 30, 40, 50};

        if(arr.length == 0){
            System.out.println("array's length should be greater than 1");
            return;
        }
        int temp = arr[arr.length - 1];

        int temp2 = arr[0];
        arr[0] = temp;

        for(int i = 0; i < arr.length - 1; i++){

            temp = arr[i+1];
            arr[i+1] = temp2;
            temp2 = temp;
        }

        for(int i = 0; i < arr.length; i++){

            System.out.println(arr[i]);
        }
    }
}
