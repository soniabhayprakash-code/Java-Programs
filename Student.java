public class Student {
    String name;
    int rollno;
    double per;
    private static int numofstudents;
    public Student(){  // default constructor

    }

    public Student(String naam,int roll,double percentage){  // constructor
        name = naam;
        rollno =  roll;
        per = percentage;
        numofstudents++;
    }

    public int getNumofstudents(){
        return numofstudents;
    }

    // public int getRollno(){  // Getter
    //     return rollno;
    // }
    // public void setRollno(int rollno){  // Setter
    //    this.rollno = rollno;
    // }
}
