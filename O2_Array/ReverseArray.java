package O2_Array;

public class ReverseArray {
    public static void main(String[] args){

        int[] arr = {10,20,30,40,50};

        if(arr.length == 0){
            System.out.println("array's length should be greater than 1");
            return;
        }

        int left = 0, right = arr.length - 1;

        while (left < right){

            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }

        for(int i = 0; i < arr.length; i++){
            System.out.println(arr[i]);
        }
    }
}
