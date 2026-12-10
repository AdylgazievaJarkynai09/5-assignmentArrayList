import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
public class Task13 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();

        ArrayList<Integer> nums = new ArrayList<>();


        for (int i = 0; i < n; i++) {
            int num = input.nextInt();
            nums.add(num);
        }

        Collections.sort(nums);

        ArrayList<Integer> left = new ArrayList<>();
        ArrayList<Integer> right = new ArrayList<>();

        for (int i=0; i<n; i++) {
            if (i % 2 == 0) {
                left.add(nums.get(i));
            } else {
                right.add(0, nums.get(i));
            }
        }

        for (int num : right) {
            left.add(num);
        }

        for (int num : left) {
            System.out.print(num + " ");
        }

    }
}
