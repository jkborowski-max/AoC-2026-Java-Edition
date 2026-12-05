import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;

public class Day3 {
    public static boolean contains(ArrayList<int[]> trees, float[] tree) {
        for (int[] i : trees) {
            if(i[0] == (int) tree[0] && i[1] == (int) tree[1]) {
                return true;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        File file = new File("input.txt");
        ArrayList<int[]> trees = new ArrayList<>();
        try (Scanner scanner = new Scanner(file)){
            int row = 0;
            while (scanner.hasNext()) {
                String line = scanner.nextLine();
                for (int col = 0; col < line.length(); col++) {
                    char ch = line.charAt(col);
                    if (ch == '#') {
                        int[] pos = {row, col};
                        trees.add(pos);

                    }
                }
                row++;
            }
            scanner.close();
        }
        catch (FileNotFoundException err) {
            System.out.println("errpor file not found");
        }
        int t = 0;
        for (int a = 0; a < trees.size(); a++) {
            for (int b = 0; b < trees.size(); b++) {
                int r1 = trees.get(a)[0];
                int c1 = trees.get(a)[1];
                int r2 = trees.get(b)[0];
                int c2 = trees.get(b)[1];
                if (Math.abs(r1 - r2) == Math.abs(c1 - c2) && r2 > r1 && c2 > c1) {
                    float[] c = {r1, c2};
                    float[] d = {r2, c1};
                    if (Day3.contains(trees, c) && Day3.contains(trees, d)) {
                        t++;
                    }
                }
            }
        }
        System.out.println(t);

        t = 0;
        for (int a = 0; a < trees.size(); a++) {
            for (int b = a+1; b < trees.size(); b++) {
                int r1 = trees.get(a)[0];
                int c1 = trees.get(a)[1];
                int r2 = trees.get(b)[0];
                int c2 = trees.get(b)[1];
                float rcent = (r1 + r2) / 2f;
                float ccent = (c1 + c2) / 2f;
                float rgap = r2 - rcent;
                float cgap = c2 - ccent;
                float[] c = {rcent + cgap, ccent - rgap};
                float[] d = {rcent - cgap, ccent + rgap};
                if ((c[0] % 1) + (c[1] % 1) + (d[0] % 1) + (d[1] % 1) == 0) {
                    if (Day3.contains(trees, c) && Day3.contains(trees, d)) {
                        t++;
                    }

                }      
            }
        }
        System.out.println(t/2);
    }
}
