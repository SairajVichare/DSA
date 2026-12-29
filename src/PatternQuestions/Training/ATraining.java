package PatternQuestions.Training;

class Student
{
    String name="sairaj";

    @Override
    public String toString()
    {
        return "Name of the Student is " + name;
    }
}




public class ATraining
{
    static void main()
    {
        Student s1 = new Student();
        System.out.println(s1);

    }

}
