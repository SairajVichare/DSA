package Arrays;

import java.util.Arrays;

public class SortArray
{
    static void main() {
        int[] arr ={3,5,2,4,3,43,56,4,34,55};
        print(arr);
        Arrays.sort(arr);
        print(arr);
    }

    static void print(int[] arr) {
        for(int i =0; i<arr.length; i++)
            System.out.print(arr[i]+" ");
        System.out.println();
    }

}
