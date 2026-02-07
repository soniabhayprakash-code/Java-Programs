import java.util.Scanner;
public class TowerofHanoi {
    public static void solveHanoi(int n, char fromRod,char helperRod,char toRod) {
        if (n == 1) {
            System.out.println("Move disk from rod " + fromRod + " to rod " + toRod);
            return;
        }
        solveHanoi(n - 1, fromRod, toRod, helperRod);
        System.out.println("Move disk from rod " + fromRod + " to rod " + toRod);
        solveHanoi(n - 1, helperRod, fromRod, toRod);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        solveHanoi(n, 'A', 'B', 'C');
    }
}

