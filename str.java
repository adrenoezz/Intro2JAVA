// STRINGS IN JAVA
public class Main {
    public static void main(String[] args) {
        String personalised = myGreet("adrenoez");
        System.out.println(personalised);
    }

    static String myGreet(String name) {
        String message = "hello " + name;
        return message;
    }
}
