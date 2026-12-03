import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

public class Day2 {
    public static int find(String data) {
        String colours = "roygbv";
        int length = 0;
        int prev = 0;
        for (int i = 0; i < data.length(); i++) {
            char order = data.charAt(i);
            int index = colours.indexOf(order);
            if (index == prev) {
                length += colours.length();
            }
            else {
                int dist = (index - prev);
                if (dist < 0) {
                    dist = colours.length() + dist;
                }
                length += dist;
            }
            prev = index;
        }
        return length;
    }
    public static void main(String[] args) {
        File file = new File("input.txt");
        String data = "";
        try (Scanner scanner = new Scanner(file)) {
            data += scanner.nextLine();
            scanner.close();
        }
        catch (FileNotFoundException e) {
            System.out.println("File not found");
        }
        System.out.println(find(data));

        String sorted = "";
        String sort_ord = "rvbgyo";
        for (int i = 0; i < sort_ord.length(); i++) {
            for (int j = 0; j < data.length(); j++) {
                if (sort_ord.charAt(i) == data.charAt(j)) {
                    sorted += data.charAt(j);
                }
            }
        }
        System.out.println(find(sorted)); 
    }
}
