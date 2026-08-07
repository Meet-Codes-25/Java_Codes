/*
Problem Statement:

Write a Java program to check whether a marriage is legally valid based on the ages of a male and a female.

Conditions:
- A male must be at least 21 years old.
- A female must be at least 18 years old.

The program should:
- Take male age and female age as input from the user.
- Use a separate method `status()` that takes both ages and returns:
  - "valid" if both ages satisfy the conditions.
  - "not valid" otherwise.
- Display the marriage status to the user.
*/
import java.util.Scanner;
class AgeValidityForMarriage

{
    static String ageValidity(int maleAge, int femaleAge)
    {
        if(maleAge>=21 && femaleAge>=19)
        {
            return "Both are Ready for marraige";
        }
        else if(maleAge<=21 && femaleAge>=19)
        {
            return "Male is not eligible for marraige";
        }
        else if(maleAge>=21 && femaleAge<=19)
        {
            return "Female is not eligible for marraige";
        }
        else
        {
            return "both are not eligible for marraige";
        }
    }
    public static void main(String args[])
    {
        Scanner obj = new Scanner(System.in);
        int a=0;
        int b=0;
        System.out.println("Enter the Male age::");
        a=obj.nextInt();
        System.out.println("Enter the Female age::");
        b=obj.nextInt();
        // System.out.println(AgeValidityForMarriage.ageValidity(a,b)); method 1 to print 
        String output = AgeValidityForMarriage.ageValidity(a,b);
        System.out.println(output); //method 2 to print
    }
}

// A static method can be called using the class name without creating an object.