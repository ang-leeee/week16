package scenario;
import java.util.Scanner;

public class MAIN
{
    
    public static void main(String[] args)
  {
        Scanner scan=new Scanner(System.in);
        
        System.out.println("Enter the number of students:");
        int num=Integer.parseInt(scan.nextLine());
        String[] inputLines=new String[num + 1];
        inputLines[0]="Name, Age, School, Grade, ID, Phone";
        
        for (int i=1; i<=num; i++)
        {
            System.out.println("Enter the information about student " + i + ":");
            inputLines[i]=scan.nextLine();
        }
        
        Student[] studentArray=CensusStudent.parseCSV(inputLines);
        String report=CensusStudent.generateCensusReport(studentArray);
       
        System.out.println(report);  
       
        System.out.println("Average Age: " + CensusProcessor.averageAge(studentArray));
       
        Student longest = CensusProcessor.findLongestName(studentArray);
        if (longest != null)
        {
            System.out.println("Longest Name: " + longest.getName());
        }
       
        System.out.println("Enter grade to count:");
        int g=Integer.parseInt(scan.nextLine());
        System.out.println("Total in grade " + g + ": " + CensusProcessor.countByGrade(studentArray, g));

        System.out.println("Enter school to find:");
        String school=scan.nextLine();
        Student[] matches=CensusProcessor.findBySchool(studentArray, school);
        System.out.println("Found " + matches.length + " students.");
}
}