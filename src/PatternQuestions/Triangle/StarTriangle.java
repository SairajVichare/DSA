package PatternQuestions.Triangle;

import java.util.Scanner;

public class StarTriangle
{
    static void main() {

        Scanner sc = new Scanner(System.in);

//        Startriangle

//        int n = sc.nextInt();
//        for (int i = 1; i <= n; i++)
//        {
//            for (int j = 1; j <= i; j++)
//            {
//                System.out.print("* ");
//            }
//            System.out.println();
//        }


//        StarAlphabetTriangle

//        int n = sc.nextInt();
//        for(int i =1; i <=n; i++)
//        {
//            for(int j =1; j<=i; j++)
//            {
//                System.out.print((char)(i+96));
//            }
//            System.out.println();
//        }

//        StarNumberTriangle

        int n = sc.nextInt();
        for(int i =1; i <=n; i++)
        {
            for(int j =1; j<=i; j++)
            {
                System.out.print(j);
            }
            System.out.println();
        }


    }
}



