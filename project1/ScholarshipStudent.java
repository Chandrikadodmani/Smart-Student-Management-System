public class ScholarshipStudent extends Student {

    public ScholarshipStudent(int studentId, String name, double marks) {
        super(studentId, name, marks);
    }

    @Override
    public void calculateGrade() {
        double bonusMarks = getMarks() + 5;

        if (bonusMarks >= 90)
            setGrade('A');
        else if (bonusMarks >= 75)
            setGrade('B');
        else if (bonusMarks >= 60)
            setGrade('C');
        else
            setGrade('F');
    }
}
