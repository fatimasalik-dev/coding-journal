public class Secondd {
    int y = 9;

    public static void main(String[] args) {
        Mainn myobj = new Mainn();
       // myobj.x = 109; / when declared final, we cant override

        System.out.println(myobj.x);
        // ahaaa, we created object of another class and now we can use its variable,
        // and method also
        Secondd s = new Secondd();

        myobj.have();
        System.out.println(s.y);
        rest();
    }

    static void rest() {
        System.out.println("I am a Second class method");
    }

}
