
package practicalwork.codeconvention;

public class Singleton {

    private static Singleton instance;

    private Singleton() {
        System.out.println("Об'єкт Singleton створено");
    }

    public static Singleton getInstance() {
        if (instance == null) {
            instance = new Singleton();
        }
        return instance;
    }

    public void showMessage() {
        System.out.println("Патерн Singleton працює!");
    }
}

