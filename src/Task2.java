import java.util.ArrayList;
import java.util.Scanner;
public class Task2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int count = 0;

        ArrayList<String> res = new ArrayList<>();
        for (int i=0; i<n; i++) {
            String words = input.next();
            res.add(words);
            if (words.startsWith("A")) {
                count ++;
            }
        }
        System.out.println(count);
    }
}