package gr.aueb.cf;

public class ShallowAndDeepCopy {

    public static void main(String[] args) {


    }

    public static int[] deepCopy(int[] arr){
        int [] destinationArr = new int[arr.length];

        for (int i = 0; i < arr.length; i++){
            destinationArr[i] = arr[i];
        }

        return destinationArr;
    }


}
