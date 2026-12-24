class Bottle {
    String color;
    String material;
    int price;
    float weight;
    static String rr = "lalaaq";

    public static void main(String[] args) {
        Bottle btl = new Bottle();
        btl.color = "yellow";
        btl.material = "plastic";
        btl.price = 1;
        btl.weight = 12e-3f;

        Bottle btl2 = new Bottle();
        btl2.color = "white";
        btl2.material = "glass";
        btl2.weight = 3.1f;
        btl2.price = 4;

        System.out.println(btl.color);
        System.out.println(btl.material);
        System.out.println(btl.price);
        System.out.println("weight of bottle 1 is: " + btl.weight + "gram");

        System.out.println("weight of bottle 2 is: " + btl2.weight + "gram");

        contain();
        contain();
        contain();
        contain();
        contain();
        sound();
        System.out.println(rr);

    }

    static String contain() {
        return rr;

    }

    static void sound() {

        System.out.println("the bottle 1 gives sound");
    }

    public Bottle() {

        System.out.println("I am constructor");
    }

}
