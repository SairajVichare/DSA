package PatternQuestions.Triangle;

import java.util.Scanner;

//1
//A B
//1 2 3
//A B C D
//1 2 3 4 5
public class DiffTriangle
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        int n= input.nextInt();

        for(int i =1; i<=n;i++)
        {
            for(int j=1; j<=i;j++)
            {
                if(i%2!=0)
                {
                    System.out.print(j + " ");
                }
                else
                {
                    System.out.print((char) (j+64) + " ");
                }
            }
            System.out.println();
        }
    }
}
