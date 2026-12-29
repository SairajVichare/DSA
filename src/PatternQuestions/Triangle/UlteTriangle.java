package PatternQuestions.Triangle;




import java.util.Scanner;

public class UlteTriangle
{
    static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

//        ultaAlphabet triangle
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n+1-i; j++){
                System.out.print((char) (i+64) + " ");}
            System.out.println();
        }

//       ulta number triangle

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n+1-i; j++){
                System.out.print(j + " ");}
            System.out.println();
        }


//        ulta star
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n+1-i; j++){
                System.out.print("* ");}
            System.out.println();
        }



    }
}
