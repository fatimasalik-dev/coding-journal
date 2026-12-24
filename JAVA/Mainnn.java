public class Mainnn {

    public static void fullThrottle(){
        System.out.println("The car is going fast");
    }
public static void speed(int maxSpeed){
System.out.println("Max speed is: " + maxSpeed);

}

     public static void main(String[] args) {
        // Mainnn myCar = new Mainnn();
       fullThrottle();
       speed(200); // we even cant call class's own method without creating object!
// oh, that depends whether we use the keyword static or no

Mainnn myObj = new Mainnn();
     }
public Mainnn(){

    System.out.println("I am constructor");
}

}
