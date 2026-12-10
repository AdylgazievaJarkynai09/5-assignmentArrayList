import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
public class Task11 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Scanner line = new Scanner(input.nextLine());

        ArrayList<Integer> res = new ArrayList<>();

        while (line.hasNextInt()) {
            int nums = line.nextInt();
            res.add(nums);
        }

        Collections.sort(res);

        for (int num : res) {
            System.out.print(num + " ");
        }
    }
}
