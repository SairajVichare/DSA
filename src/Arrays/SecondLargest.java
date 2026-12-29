package Arrays;

public class SecondLargest
{
    static void main() {
        int[] arr = {3,5,4,6,10,10,7};
        int max=Integer.MIN_VALUE, smax =Integer.MIN_VALUE;

        //cal max first
        for(int i=0; i<arr.length; i++) { if(arr[i]>max) max=arr[i]; }

        //cal smax
        for(int i=0; i<arr.length; i++) if (arr[i]>smax && arr[i] !=max) smax=arr[i];

        System.out.println(max +"   "+ smax);

    }


}
