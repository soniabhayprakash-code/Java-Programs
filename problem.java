public class problem {
    public static void main(String[] args){
        int a = 10;
        int b = 100;
        // int temp;
        // temp = a;
        // a = b;
        // b = temp;
        a = a + b;
        b = a - b;
        a = a - b;

        System.out.println("Swap value of a is "+a);
        System.out.println("Swap value of b is "+b);
    }
}