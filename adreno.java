public class adreno { // ADDITION OF STRINGS...
    public static void main(String[] args) {
        String name1="ani";
        String name2="gaming";
        String name3="adreno";

        System.out.println(name1+ " "+name2+ " " +name3+ " ");

    }

}

CASTING IN JAVA IMPLICIT AND EXPLICIT TYPE CASTING...
public class adreno{
    public static void main(String[] args) {
        int a=10;
        float b=a;
        System.out.println(b); // Implicit type

    }

}

public class adreno{ // explicit type casting
    public static void main(String[] args) {
        float a= 10.444f;
        int b= (int)a;                      
        System.out.println(b); 
    }
}

import java.util.Scanner; //next---> prints single line , nextline---> prints full line
public class adreno {

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("import name:");
        String name= sc.next();
        System.out.println(name);
        sc.close();

    }
}

WHENVEVER && STATEMENTS IS USED ITS NECESSARY TO HAVE BOTH OF THE CONDITIONS TRUE
WHENVEVER || STATEMENTS IS USED ITS NECESSARY TO HAVE EITHER ONE OF THE CONDITIONS TRUE

public class adreno {

    public static void main(String[] args) {
        int a=50;
        int b= 33;
        if (a<50 && b<33);
        System.out.println("both less than 50");

        if(a<50 || b<33);
        System.out.println("try after some time");
    }
}

BREAK AND CONTINUE 

public class adreno {

    public static void main(String[] args) {
        int i=0;

        while (true) {
           i=i+1;

           if(i==3){
            continue;
           }
           System.out.println(i);

           if(i==5){
            break;
           }
        }

    }
}


MULTIPLE IF-ELSE
public class adreno {
    public static void main(String[] args) {

        int salary = 15000; // example

        if (salary > 30000) {
            salary += 2000;
        } else if (salary > 20000) {
            salary += 3000;
        } else {
            salary += 1000;
        }

        System.out.println("Updated salary = " + salary);
    }
}

# REVERSE THE STRING

public class adreno{
    public static void main(String[] args) {
        int num= 1235567;
        int ans=0;

        while (num>0){
            int rem=num%10;
            num /= 10;
            ans= ans*10+rem;
            
        }
        System.out.println(ans);
    }
}
