package O2_Array;

public class RemoveDuplicates {

    public static void main(String[] args){

        int[] arr = {1, 2, 2, 3, 3, 4, 4};
        int lastuindex = 1;
        int lastuele = arr[0];

        for(int i = 1; i < arr.length; i++){

            if(arr[i] == lastuele){
                continue;
            }else{

                arr[lastuindex] = arr[i];
                lastuindex++;
                lastuele = arr[i];
            }
        }

        for(int i = 0; i<arr.length;i++){
            System.out.println(arr[i]);
        }

    }
}