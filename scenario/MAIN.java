package scenario;
import java.util.Scanner;

public class MAIN
{
    public static void main(String[] args)
    {
        Scanner scan=new Scanner(System.in);
        
        System.out.println("Number of students:");
        
        int num=Integer.parseInt(scan.nextLine());
        
        String[] inputLines=new String[num + 1];
        
        inputLines[0]="Name, Age, School, Grade, ID, Phone";
        
        for (int i=1; i<=num; i++)
        {
            System.out.println("Enter info of student " + i + ":");
            inputLines[i]=scan.nextLine();
        }
        
        Student[] studentArray=CensusStudent.parseCSV(inputLines);
        
        String report=CensusStudent.generateCensusReport(studentArray);
       
        System.out.println(report);
}
}