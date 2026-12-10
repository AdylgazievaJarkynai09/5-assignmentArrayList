import java.util.ArrayList;
import java.util.Scanner;
public class Task4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int count = 0;
        double sum = 0;

        ArrayList<Integer> res = new ArrayList<>();

        for (int i=0; i<n; i++) {
            int nums = (int) (Math.random() * 201 ) - 100;
            res.add(nums);
            if (nums < 0) {
                count ++;
                sum += nums;
            }
        }

        System.out.println(count + " " + sum);

    }
}