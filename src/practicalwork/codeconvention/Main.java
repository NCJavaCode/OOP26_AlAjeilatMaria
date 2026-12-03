package practicalwork.codeconvention;

public class Main {
        public static void main(String[] args) {

                Student student1 = StudentFactory.createStudent(
                        "it",
                        "Марія",
                        18,
                        "Інженерія програмного забезпечення"
                );

                Student student2 = StudentFactory.createStudent(
                        "design",
                        "Анна",
                        19,
                        "Графічний дизайн"
                );

                System.out.println("=== IT Student ===");
                student1.showInfo();

                System.out.println();

                System.out.println("=== Design Student ===");
                student2.showInfo();

                System.out.println();

                student1.showInfo("Програмування");
                student1.showInfo("Програмування", 85);

                System.out.println("\n=== Singleton ===");

                Singleton first = Singleton.getInstance();
                Singleton second = Singleton.getInstance();

                first.showMessage();

                System.out.println("Один і той самий об'єкт: " + (first == second));

                System.out.println("\n=== Wrapper ===");

                Student wrappedStudent = new StudentWrapper(student1);
                wrappedStudent.showInfo();
        }
}