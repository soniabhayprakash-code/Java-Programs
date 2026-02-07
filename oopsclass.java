public class oopsclass {

    static class student{
        String name;
        int rollno;
        float percentage;
    }
    public static void main(String[] args) {
        student x = new student();
        x.name = "Abhay prakash";
        x.rollno = 1230432014;
        x.percentage = 82.4f;
        System.out.println(x.name+" soni");
        System.out.println(x.rollno+100);
        System.out.println(x.percentage-2);
    }
    
}
