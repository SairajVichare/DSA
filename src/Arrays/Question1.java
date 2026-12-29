package Arrays;

//multiply odd indexed elements by 2 and add 10 to even indexed elements

public class Question1
{
    static void main() {
        int[] arr= {3,5,2,4,3,43,56,4,34,55};
        sol(arr);

    }

    private static void sol(int[] arr) {
        for(int i=0; i<arr.length;i++)
        {
            if(i%2==0)
                System.out.print((arr[i]+10)+" ");
            else
                System.out.print((arr[i]*2)+" ");

        }
    }
}
