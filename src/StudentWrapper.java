package practicalwork.codeconvention;

public class StudentWrapper extends Student {

    private Student student;

    public StudentWrapper(Student student) {
        super(student.getName(), student.getAge(), student.getSpecialty());
        this.student = student;
    }

    @Override
    public void showInfo() {
        System.out.println("=== Інформація про студента ===");
        student.showInfo();
        System.out.println("Інформацію успішно виведено!");
    }
}
