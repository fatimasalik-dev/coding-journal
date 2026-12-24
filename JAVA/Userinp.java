
// import java.lang.*;

import java.util.Scanner;

public class Userinp {

    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);
        System.out.println("pleaes enter integer numbers: ");
        int a, b, c;
        a = s.nextInt();
        b = s.nextInt();
        c = a + b;
        System.out.println("the sum is: " + c);

    }

}

