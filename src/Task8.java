import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
public class Task8 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();

        ArrayList<Integer> res = new ArrayList<>();

        for (int i=0; i<n; i++) {
            int nums = input.nextInt();
                res.add(nums);
        }

        int min = Collections.min(res);
        int origin = min / 2;

        for (int num : res) {
            System.out.print((num-origin) + " ");
        }
    }
}