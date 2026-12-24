
public class Literals {

public static void main(String arg[]){


    byte b1 = 10;
    byte b2 = 0b1010;
    byte b3 = 012;
    byte b4 = 0xA;

    System.out.println(b1);
        System.out.println(b2);
    System.out.println(b3);
    System.out.println(b4);

// long l = 200;   this does not give error

long l = 200_000_000_000L;
System.out.println(l);

// int i = 129L; cant store long number into int type


// float f = 12.33;    cant store bigger (double) into float
double d = 129_99.33;

// double d = 12999.334_44;  underscore is not allowed after decimal point

// System.out.println(f);
System.out.println(d);



}

}