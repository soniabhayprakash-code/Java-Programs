import java.util.Scanner;
public class areaandperimeter{
      public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter length of a rectangle:");
        float n = sc.nextFloat();
        System.out.print("Enter breath of a rectangle:");
        float m = sc.nextFloat();
        float area = n*m;
        float peri = 2*(n+m);
        if(area>peri){
            System.out.println("Area is:"+area);
            System.out.println("Perimeter is:"+peri);
            System.out.println("Area is greater than Perimeter.");
        }
        else if(area<peri){
            System.out.println("Area is:"+area);
            System.out.println("Perimeter is:"+peri);
            System.out.println("Area is less than Perimeter.");
        }
        else{
            System.out.println("Area is:"+area);
            System.out.println("Perimeter is:"+peri);
            System.out.println("Area is equal to Perimeter.");
        }
      }
} 