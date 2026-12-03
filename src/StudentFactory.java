
package practicalwork.codeconvention;

public class StudentFactory {

    public static Student createStudent(
            String type,
            String name,
            int age,
            String specialty) {

        switch (type.toLowerCase()) {
            case "it":
                return new ITStudent(name, age, specialty);

            case "design":
                return new DesignStudent(name, age, specialty);

            default:
                throw new IllegalArgumentException(
                        "Unknown student type: " + type
                );
        }
    }
}
