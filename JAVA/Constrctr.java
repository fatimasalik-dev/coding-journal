public class Constrctr {
    int x;

    public static void main(String[] args) {
        Constrctr con = new Constrctr(6); // oh this object calls the constructor method
        System.out.println(con.x);
        // here used object to access variable

    }

    public Constrctr(int x) {
        this.x = x;
        // when dont use 'this' the value for x is 0, but when use, it correclty assigns
        // to 6
        System.out.println("I am created, constructor, a special method of the class Constrctr");
    }
}
