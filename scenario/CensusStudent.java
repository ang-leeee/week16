package scenario;

public class CensusStudent
{
    public static Student[] parseCSV(String[] csv)
    {
        int size = csv.length - 1;
        Student[] students = new Student[size];
        
        for(int i=1; i<csv.length; i++)
        {
            String[] first=csv[i].split(",");
            String name=first[0].trim();
            int age=Integer.parseInt(first[1].trim());
            String school=first[2].trim();
            int grade=Integer.parseInt(first[3].trim());
            String citizenship=first[4].trim();
            String phone=first[5].trim();
            students[i - 1] = new Student(name, age, school, grade, citizenship, phone);
        }
        
        return students;
    }
    
    public static boolean isValidCitizenship(String citizen)
    {
        String id=citizen.trim();
        
        if (id.length() !=10)
        {
            return false;
        }
        
        if (id.charAt(2) !='-')
        {
            return false;
        }
        
        for (int i=0; i<id.length(); i++)
        {
           if (i==2)
           {
                continue;
           }
           char c = id.charAt(i);
           if (Character.isDigit(c)==false)
           {
                return false;
           }
        }
        
        return true;
    }
    
    public static Student[] findBySchool(Student[] students, String schoolName)
    {
      int count=0;
      
      for (int i=0; i<students.length; i++)
      {
            String currentSchool = students[i].getSchool();
            if (currentSchool.equalsIgnoreCase(schoolName))
            {
                count=count+1;
            }  
      }
      
      Student[] matches=new Student[count];
      int index=0;
      
      for (int i=0; i<students.length; i++)
      {
            String currentSchool=students[i].getSchool();
            if (currentSchool.equalsIgnoreCase(schoolName))
            {
                matches[index]=students[i];
                index=index+1;
            }
      }
      
      return matches;
    }
    
    public static String generateCensusReport(Student[] students)
    {
        String report = "";
        report += "====================================\n";
        report += "      NATIONAL STUDENT CENSUS       \n";
        report += "=======================I=============\n";
       
        for (int i=0; i<students.length; i++)
        {
            Student s=students[i];
            String initials=s.getNameInitials();
            String status="Invalid";
            if (isValidCitizenship(s.getCitizenship())==true)
            {
                status="Valid";
            }
            report += initials + " " + s.getName();
            report += " | Age: " + s.getAge();
            report += " | Status: " + status + "\n";
        }
        
        return report;
    }
}