import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.ArrayList;

public class Day5 {
    public static int apply(int current, String button) {
        int num = 0;
        if (button.equals("oct")) 
            num = Integer.parseInt(Integer.toOctalString(current));
        else if (button.contains("*")) 
            num = current * Integer.parseInt(button.substring(1));
        else if (button.contains("/")) 
            num = current / Integer.parseInt(button.substring(1));
        else if (button.contains("-")) 
            num = Integer.parseInt(Integer.toString(current).replace(button.charAt(0), button.charAt(3)));
        else if (button.equals("bksp")) 
            num = current / 10;
        else 
            num = current * 10 + Integer.parseInt(button);
        return num;
    }

    public static void main(String[] args) {
        File file = new File("input.txt");
        String[] data = null;
        try (Scanner scanner = new Scanner(file)) {
            data = scanner.nextLine().replace("]", "").replace("[", "").split(" ");
        }
        catch (FileNotFoundException err) {
            System.out.println(err);
        }
        
        ArrayList<Integer> vals3 = new ArrayList<>();
        ArrayList<Integer> vals = new ArrayList<>();
        ArrayList<Integer> check = new ArrayList<>();
        ArrayList<Integer> new_check = new ArrayList<>();
        check.add(0);
        int i = 0;
        while (!check.isEmpty()) {
            new_check.clear();
            for (int j : check) {
                for (String b : data) {
                    int r = apply(j, b);
                    if (!vals.contains(r)) {
                        if (i<3 || r < 10000) {
                            new_check.add(r);
                        }
                        if (r < 10000) {
                            vals.add(r);
                        }
                        if (i < 3) {
                            vals3.add(r);
                        }
                    }
                }
            }
            i++;
            check = new ArrayList<>(new_check);
        }

        int t1 = 0;
        for (int val : vals3) 
            t1 += val;
        System.out.println(t1);

        int t2 = 0;
        for (int val : vals) 
            t2 += val;
        System.out.println(t2);
    }
}
