public class odeven {

    public static void main(String[] args) {

        checkNumber(36);

    }

    public static void checkNumber(int a) {
        String status = ((a % 2) == 0) ? "even" : "odd";
        System.out.println(status);

    }
}