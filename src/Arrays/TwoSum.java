package Arrays;

public class TwoSum
{
    public static void main(String[] args)
    {
        System.out.println("Two Sum");
        int[] arr = {3,3,45,43,2,25,65,4,3,222,34,5} ;
        int target = 9;
        System.out.println(twoSum(arr,target));
    }
    public static boolean twoSum(int[]arr, int target)
    {
        for(int i=0;i<arr.length;i++)
        {
            for(int j =i+1; j<arr.length; j++)
            {
                if(arr[i]+arr[j]==target)
                    return true;

            }
        }

        return false;

    }

}
