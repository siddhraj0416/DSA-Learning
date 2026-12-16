package O2_Array;

public class MoveNegaticToOneSide {
    public static void main(String[] args){

        int[] arr = {1, -2, 3, -4, 5, -6};

        int front=0;

        for(int i =0; i<arr.length; i++){

            if(arr[i] < 0){
                int temp = arr[front];
                arr[front] = arr[i];
                arr[i] = temp;
                front++;
            }
        }
        for(int e : arr){
            System.out.println(e);
        }
    }
}
