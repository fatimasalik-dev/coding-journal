
public class Learning {
    String subject = "java";

    public static void main(String[] args) {
        Learning study = new Learning(); // object
        System.out.println("I am learning: " + study.subject);
        Learning.enjoy();

    }

    static void enjoy() { // method for the object

        System.out.println("learning is joy");
    }
}