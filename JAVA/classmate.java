
public class classmate {
    String country = "Afghanistan";

    public static void main(String[] args) {

        classmate ali = new classmate();
        System.out.println("Ali is from: " + ali.country);
        sayHi();
    }

    static void sayHi() {

        System.out.println("classmate greet another classmate.");
    }

}