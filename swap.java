import java.util.Scanner; //SUM OF 2 NOS

public class Main{
    public static void main(String[] args) {
        sum();
    }
    static void sum (){
        Scanner in= new Scanner(System.in);
        System.out.println("enter number 1:");
        int num1= in.nextInt();
        System.out.println("enter number 2:");
        int num2= in.nextInt();
        int sum = num1+num2;
        System.out.println("the sum = "+ sum);
    }
}

use scanner to gain input from useer

public class Main{
    public static void main(String[] args) {
        int a=20;
        int b=56;

        int temp =a;
        a=b;
        b=temp;

        System.out.println(a+ " "+b);
    }
}

