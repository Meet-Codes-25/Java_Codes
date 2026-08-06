import java.util.Scanner;
class VotingEligibility
{
    public static void main(String args[])
    {
        Scanner obj = new Scanner(System.in);
        int age=0;
        age=obj.nextInt();
        if(age>=18)
        {
            System.out.println("Person is eligible for voting process");
        }
        else
        {
            System.out.println("Person is not eligible for voting process");
        }
    }
}