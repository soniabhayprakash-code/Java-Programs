public class oopsobject {

    static class motorcar{
        String color;
        int price;
        float average;
        int seater;
    }
    public static void main(String[] args) {
        motorcar c1 = new motorcar();  // first object
        c1.color = "Black";
        c1.price = 2000000;
        c1.average = 10.2f;
        c1.seater = 6;
        motorcar c2 = new motorcar();  // second object
        c2.color = "white";
        c2.price = 1000000;
        c2.average = 18.2f;
        c2.seater = 7;

        System.out.println(c1.color);
        System.out.println(c1.price);
        System.out.println(c1.average);
        System.out.println(c1.seater);

        System.out.println("\n");
 
        System.out.println(c2.color);
        System.out.println(c2.price);
        System.out.println(c2.average);
        System.out.println(c2.seater);
    }
}
