import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
public class Task9 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Integer> res = new ArrayList<>();

        while (true) {
            int num = (int) (Math.random() * 201) - 100;
            if (num == 0) {
                break;
            }
            System.out.print(num + " ");
            if (num > 0) {
                res.add(num);
            }
        }
        System.out.println();


        for (int num : res) {
            System.out.print(num + " ");
        }
    }
}