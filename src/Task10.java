import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
public class Task10 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();

        ArrayList<String> res = new ArrayList<>();

        for (int i=0; i<n; i++) {
            String words = input.next();
            if (words.length() > 4) {
                res.add(words);
            }
        }

        Collections.sort(res);
        for (String word : res) {
            System.out.print(word + " ");
        }
    }
}
