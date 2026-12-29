package Arrays;

import java.util.Scanner;

public class OutputInputArray
{
    public static void main (String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Size of an Array : ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i = 0; i < n; i++)
        {
            System.out.print("Enter the Elements of an Array : ");
            arr[i] = sc.nextInt();
        }
//        for(int i = 0; i < n; i++)
//        {
//            System.out.print(arr[i] + " ");
//        }

        //For printing negative numbers
        for(int i = 0; i < n; i++)
        {
            if (arr[i]<0) System.out.print(arr[i] + " ");
        }

        int sum =0;
        for(int i = 0; i < n; i++)
        {
            sum = sum + arr[i];
            System.out.println(sum);
        }

    }

}
