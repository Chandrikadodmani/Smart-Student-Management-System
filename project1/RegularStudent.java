public class RegularStudent extends Student {

    public RegularStudent(int studentId, String name, double marks) {
        super(studentId, name, marks);
    }

    @Override
    public void calculateGrade() {
        double marks = getMarks();

        if (marks >= 90)
            setGrade('A');
        else if (marks >= 75)
            setGrade('B');
        else if (marks >= 60)
            setGrade('C');
        else
            setGrade('F');
    }
}
