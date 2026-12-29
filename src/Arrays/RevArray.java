package Arrays;

//Approach	       Time	        Extra Space
//Two pointers	    O(n)	        O(1)
//New array	        O(n)            O(n)
//for loop          O(n)            O(1)

public class RevArray
{
    static void main() {
        int[] arr= {1,2,3,4,5,6,7};
        int start=0;
        int end = arr.length-1;

        while(start<end)
        {
            int temp = arr[start];
            arr[start]=arr[end];
            arr[end]=temp;

            start++;
            end--;
        }

        for(int i : arr) System.out.print(i+" ");

        //using new array
//        int[] arr = {10, 20, 30, 40, 50};
//
//        int[] rev = new int[arr.length];
//
//        for (int i = 0; i < arr.length; i++) {
//            rev[i] = arr[arr.length - 1 - i];
//        }
//
//        for (int num : rev) {
//            System.out.print(num + " ");
//        }


//using for loop

//        int[] arr = {10, 20, 30, 40, 50};
//
//        for (int i = 0; i < arr.length / 2; i++) {
//
//            int temp = arr[i];
//            arr[i] = arr[arr.length - 1 - i];
//            arr[arr.length - 1 - i] = temp;
//        }
//
//        for (int i = 0; i < arr.length; i++) {
//            System.out.print(arr[i] + " ");
//        }

    }
}
