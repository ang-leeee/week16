package scenario;

public class CensusProcessor
{
     public static Student[] findBySchool(Student[] students, String school) {
        int count=0;
        for (Student s : students)
        {
            if (s.getSchool().equalsIgnoreCase(school)) {
                count++;
            }
        }
        Student[] matches=new Student[count];
        int index=0;
        for (Student s : students)
        {
            if (s.getSchool().equalsIgnoreCase(school)) {
                matches[index++]=s;
            }
        }
        return matches;
    }

    public static int countByGrade(Student[] students, int grade) {
        int count = 0;
        for (Student s : students) {
            if (s.getGrade()==grade) {
                count++;
            }
        }
        return count;
    }

    public static double averageAge(Student[] students) {
        if (students.length==0)
        return 0.0;
        double totalAge=0;
        for (Student s : students)
        {
            totalAge+=s.getAge();
        }
        return totalAge / students.length;
    }
   
    public static Student findLongestName(Student[] students) {
        if (students==null || students.length==0)
        return null;
        Student longest=students[0];
        for (int i=1; i<students.length; i++) {
            if (students[i].getName().length() > longest.getName().length())
            {
                longest=students[i];
            }
        }
        return longest;
    }
}
