import java.util.Scanner;

public class Main{              // NESTED SWITCH
        public static void main(String[] args) {
            Scanner in = new Scanner(System.in);
            int empID = in.nextInt();
            String department = in.next();

            switch(empID){
                case 1:
                    System.out.println("Adreno is a good boy");
                    break;

                case 2:
                    System.out.println("its your boy ");
                    break;

                case 3:
                    System.out.println("dont rash on road");
                    break;

                default:
                    System.out.println("Please enter correct details");



            }



    }
}




ENHANCED NESTED SWITCH STATEMENTS...

import java.util.Scanner;

public static void main(String[] args) {
    Scanner in= new Scanner(System.in);
    int empID= in.nextInt();

    switch (empID){
        case 1-> System.out.println("whats your poison");
        case 2-> System.out.println("lets play pubg");
        case 3-> System.out.println("lets do hw");
        default-> System.out.println("wrong dept entered kindly try again");
    }

}






-----------------------------------------------------------------------------------------
