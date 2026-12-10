import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
public class Task5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();

        ArrayList<Integer> res = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            int nums = (int) (Math.random() * 201) - 100;
            res.add(nums);
        }
        for (int num : res) {
            System.out.print(num + " ");
        }
        System.out.println();

        Collections.rotate(res, 1);

        for (int num : res) {
            System.out.print(num + " ");
        }
    }
}