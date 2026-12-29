package PatternQuestions.SpecialPatterns;

import java.util.Scanner;

public class  RhombusPattern
{
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n-i; j++) {
                System.out.print("  ");
            }
//            for (int j = 1; j <= n; j++) {
//                System.out.print(j+" ");
//            }
            for (int j = 1; j <= n; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
