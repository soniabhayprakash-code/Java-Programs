public class oops1 {

    static class student{
        String name;
        int rollno;
        float percentage;
        int age;
    }

    static void change(student s){
        s.name = "Sanjay kumar";
    }
    public static void main(String[] args) {
        student x = new student();
        x.name = "Abhay prakash";
        x.rollno = 1230432014;
        x.percentage = 92.8f;
        x.age = 19;
        System.out.println(x.name);
        change(x);                    // change data by pass by reference.
        System.out.print(x.name);
    }
    
}
