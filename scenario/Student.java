package scenario;

public class Student
{
  private String name;
  private int age;
  private String school;
  private int grade;
  private String citizenship;
  private String phone;
 
  public Student(String name, int age, String school, int grade, String citizenship, String phone)
  {
      this.name=name;
      this.age=age;
      this.school=school;
      this.grade=grade;
      this.citizenship=citizenship;
      this.phone=phone;
  }
  
  public String getName()
  {
      return name;
  }
  
  public int getAge()
  {
      return age;
  }
  
  public String getSchool()
  {
      return school;
  }
  
  public int getGrade()
  {
      return grade;
  }
  
  public String getCitizenship()
  {
      return citizenship;
  }
  
  public String getPhone()
  {
      return phone;
  }
 
  public String getNameInitials(){
      String trimmedName=name.trim();
      String[] words=trimmedName.split("\\s+");
      StringBuilder sb=new StringBuilder();
     
      for(int i=0; i<words.length; i++)
      {
          String first=words[i].substring(0,1).toUpperCase();
          sb.append(first).append(".");
      }
      return sb.toString();
  }
  
  @Override
  public String toString()
  {
      return String.format("%s | %d | Grade %d | %s", name, age, grade, school);
  }
  
}