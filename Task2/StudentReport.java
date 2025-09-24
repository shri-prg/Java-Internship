package Task2;
import java.util.Scanner;
public class StudentReport {
    String name;
    int [] marks = new int[3];
    double average;
    String grade;

    public void inputDetails(Scanner sc)
    {   

        System.out.println("Enter student name: ");
        name = sc.nextLine();
        System.out.println("Enter marks for 3 subjects: ");
        for(int i=0;i<3;i++)
        {
            while(true)
            {
                try{
                    System.out.println("Subject " + (i+1) + ": ");
                    marks[i] = sc.nextInt();
                    if(marks[i]<0 || marks[i]>100)
                    {
                        System.out.println("Marks should be between 0 and 100. Please re-enter:");
                        continue;
                    }
                    break;
                }catch(Exception e)
                {
                    System.out.println("Invalid input. Please enter an integer value for marks:");
                    sc.next(); // Clear the invalid input
                }
            }

        }
    }

    public void calculateGrade()
    {
        int total = 0;
        for(int i=0;i<3;i++)
        {
            total += marks[i];
        }
        average = total / 3.0;
        if(average >= 80)
        {
            grade = "A";
        }
        else if(average >= 70)
        {
        grade = "B";
        }
        else if(average >= 50)
        {
            grade = "C";
        }
        else if(average >= 40)
        {
            grade = "D";
        }
        else
        {
            grade = "F";
        }
    }
    public void displayReport()
    {
        System.out.println("----- Student Report -----");
        System.out.println("Student Name: " + name);
        System.out.println("Marks: ");
        for(int i=0;i<3;i++)
        {
            System.out.println("Subject " + (i+1) + ": " + marks[i]);
        }
        System.out.printf("Average: %.2f\n", average);
        System.out.println("Grade: " + grade);
    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in );
        int n=0;
        while(true)
        {
            try{
                System.out.println("Enter number of students: ");
                n = sc.nextInt();
                if(n<=0)
                {
                    System.out.println("Number of students should be a positive integer. Please re-enter:");
                    continue;
                }
                break;
            }catch(Exception e)
            {
                System.out.println("Invalid input. Please enter a positive integer for number of students:");
                sc.next(); // Clear the invalid input
            }
        }
        StudentReport student [] = new StudentReport[n];
        for(int i=0;i<n;i++)
        {
            sc.nextLine(); // Consume the newline character
            student[i] = new StudentReport();
            System.out.println("Entering details for student " + (i+1) + ":");
            student[i].inputDetails(sc);
            student[i].calculateGrade();
        }
        for(int i=0;i<n;i++)
        {
            System.out.println("Report for student " + (i+1) + ":");
            student[i].displayReport();
        }
    }

    
}
