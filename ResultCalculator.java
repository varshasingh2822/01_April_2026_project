import java.util.Scanner;
public class ResultCalculator
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of subjects :");
        int n = sc.nextInt();
        int marks[]=new int[n];
        System.out.println("Enter marks of 5 subjects :");
        for(int i=0;i<n;i++)
        {
            System.out.println("Enter S" + (i+1) + " subjects mark");
            marks[i]=sc.nextInt();
        }
        System.out.print("Total marks :");
        int total=0;
        for(int i=0;i<n;i++)
        {
           total=total+marks[i];
        }
        System.out.println(total);
        int avg=total/n;
        System.out.println("Average :"+avg);

        if (avg>=90)
        {
            System.out.println("Grade : A");
            System.out.println("Pass");
        }
        else if(avg>=75)
        {
            System.out.println("Grade : B");
            System.out.println("Pass");
        }
        else if(avg>=60)
        {
            System.out.println("Grade : C");
            System.out.println("Pass");
        }
        else if(avg>=40)
        {
            System.out.println("Grade : D");
            System.out.println("Pass");
        }
        else
        {
            System.out.println("Fail");
        }
        
    }   
}
