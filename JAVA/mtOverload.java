public class mtOverload {
    public static void main(String[] args) {
        int in = plusMethod(4, 6);
        System.out.println(in);

        double d = plusMethod(4.5, 6.7);
        System.out.println(d);
mtOverload myObj = new mtOverload();

    }


    // method overloading- same name, but different parameters, and return types
    static int plusMethod(int x, int y) {
        return x + y;
    }

    static double plusMethod(double x, double y) {
        return x + y;

    }

public mtOverload(){

    System.out.println("I am constructor");
}

}
