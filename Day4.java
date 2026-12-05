import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;


public class Day4 {
    public static int check(String code) {
        boolean valid;
        int length = 1;
        int i;
        char[] arr = code.toCharArray();
        while (true) {
            valid = true;
            char[] inst = new char[length];
            i = 0;
            for (char ch : arr) {
                if (ch != '?' && inst[i] != ch && inst[i] != '\0') {
                    valid = false;
                    break;
                }
                else if (ch != '?') {
                    inst[i] = ch;
                }

                i++;
                i %= length;
            }

            if (valid) {
                return length;
            }
            length++;
        }
    }
    public static void main(String[] args) {
        File file = new File("input.txt");
        ArrayList<String> codes = new ArrayList<>();
        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNext()) {
                codes.add(scanner.nextLine());
            }
            scanner.close();
        }
        catch (FileNotFoundException err) {
            System.out.println(err);
        }
        int total = 0;
        for (String code : codes) {
            total += check(code);
        }
        System.out.println(total);
        String code = String.join("", codes);
        System.out.println(check(code));
    }
}