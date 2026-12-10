import java.util.ArrayList;
import java.util.Scanner;
public class Task1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();


        ArrayList<Integer> res = new ArrayList<>();

        for (int i=0; i<n; i++) {
            int num = (int) (Math.random() * 21) - 10;
            if (num < 0) {
                res.add(0);
            } else {
                res.add(num);
            }
        }
        System.out.println(res);
    }
}