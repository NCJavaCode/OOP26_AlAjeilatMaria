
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
        }
}
