package Arrays;

import java.util.Arrays;

public class ShallowCopyDeepCopy
{
    static void main() {
        //shallow Copy -can change original array
        int[] arr = {3,5,2,4,3,43,56,4,34,55};
        int[] x =arr;
        x[2]=4;
        System.out.println(arr[2]);

        //deep copy -only change copied array
        int[] deep= Arrays.copyOf(arr,arr.length);
        deep[2]=100;
        System.out.println(deep[2]);
        System.out.println(arr[2]);

        //Shallow Copy vs Deep Copy in Java
        //Shallow Copy	                                       |  Deep Copy
        //Copies references to nested objects.	               |  Creates independent copies of nested objects.
        //Changes to shared nested objects affect the original.|	 Changes to copied nested objects don't affect the original.
        //Objects are shared.	                               |  Objects are independent.
    }
}
