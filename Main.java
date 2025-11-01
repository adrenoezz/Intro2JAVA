ENHANCED SWITCH
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter fruit: ");
        String fruit = in.next();

        switch(fruit) {
            case "mango" -> System.out.println("king of fruits");
            case "orange" -> System.out.println("sour fruit");
            case "chikoo" -> System.out.println("sweet brown fruit");
            case "banana" -> System.out.println("slightly yuck fruit");
            case "apple" -> System.out.println("an apple a day keeps doctor away");
            default -> System.out.println("fruit not in list");
        }

        in.close();
    }
}
----------------------------------------------------------------------------------------------------------
SWITCH+NESTED LOOP
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String fruit = in.next();

        if(fruit.equals("mango")){
            System.out.println("king of fruits");
        }
        if(fruit.equals("apple")){
            System.out.println("a sweet yummy yummy fruit!");
        }
    }
}
----------------------------------------------------------------------------------------------------------
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter day number: ");
        int day = in.nextInt();

        switch (day) {
            case 1 -> System.out.println("Monday");
            case 2 -> System.out.println("Tuesday");
            case 3 -> System.out.println("Wednesday");
            case 4 -> System.out.println("Thursday");
            case 5 -> System.out.println("Friday");
            case 6 -> System.out.println("Saturday");
            case 7 -> System.out.println("Sunday");
            default -> System.out.println("Invalid day number");
        }

        in.close();
    }
}
