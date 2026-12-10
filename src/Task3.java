import java.util.ArrayList;
import java.util.Scanner;
public class Task3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int m = input.nextInt();

        String res = "";

        ArrayList<Integer> first = new ArrayList<>();
        ArrayList<Integer> second =new ArrayList<>();


        for (int i=0; i<n; i++) {
            int nums = input.nextInt();
            first.add(nums);
        }

        for (int i=0; i<m; i++) {
            int nums = input.nextInt();
            second.add(nums);
        }

        for (int num : second) {
            first.add(num);
        }

        for (int num : first) {
            res += num + " ";
        }
        System.out.println(res.trim());
    }
}