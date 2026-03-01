public abstract class Student {
    private int studentId;
    private String name;
    private double marks;
    private char grade;

    public Student(int studentId,String name,double marks){
    this.studentId=studentId;
    this.name=name;
    this.marks=marks;
    
}
public int getStudentId(){
    return studentId;
}
public String getName(){
    return name;
}
public double getMarks(){
    return marks;
}
public char getGrade(){
    return grade;
}
public void setMarks(double marks){
    this.marks=marks;
}
public void setGrade(char grade){
    this.grade=grade;
}
public abstract void calculateGrade();

public void displayDetails(){
    System.out.println("ID :"+studentId);
    System.out.println("Name :"+name);
    System.out.println("Marks:"+marks);
    System.out.println("Grade :"+grade);
}
}



