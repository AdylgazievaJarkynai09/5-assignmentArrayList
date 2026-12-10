import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
public class Task12 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();

        ArrayList<Integer> odd = new ArrayList<>();
        ArrayList<Integer> even = new ArrayList<>();

        for (int i=0; i<n; i++) {
            int nums = input.nextInt();
            if (nums % 2 != 0) {
                odd.add(nums);
            } else {
                even.add(nums);
            }
        }

        Collections.sort(odd);
        Collections.sort(even, Collections.reverseOrder());

        for (int num : even) {
            odd.add(num);
        }
        for (int num : odd) {
            System.out.print(num + " ");
        }
    }
}