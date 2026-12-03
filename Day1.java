import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.HashMap;
import java.util.ArrayList;

public class Day1 {
  public static void main(String[] args) {
    File file = new File("input.txt");

    HashMap<Integer, Integer> data = new HashMap<>();
    try (Scanner scanner = new Scanner(file)) {
        int val;
        while (scanner.hasNextInt()) {
          val = scanner.nextInt();
          if (data.containsKey(val)) {
            int current_val = data.get(val);
            data.put(val, current_val+1);
          }
          else {
            data.put(val, 1);
          }
          
        }
        scanner.close();
      }
    catch (FileNotFoundException e){
      System.out.println("Error has occured");
    }
    ArrayList<ArrayList<Integer>> sorted = new ArrayList<>(); 
    for (int key : data.keySet()) {   // sorts by the values
      int count = data.get(key);
      int ind = 0;
      for (ArrayList<Integer> i : sorted) {
        if (count > i.get(1)) {
          ArrayList<Integer> n = new ArrayList<>();
          n.add(key);
          n.add(count);
          sorted.add(ind, n);
          ind = -1;
          break;
        }
        ind++;
      }
      if (ind != -1) {
        ArrayList<Integer> n = new ArrayList<>();
        n.add(key);
        n.add(count);
        sorted.add(n);
      }
    }
    int length = sorted.size()-1;
    int most = sorted.get(0).get(0) * sorted.get(1).get(0) * sorted.get(2).get(0);
    int least = sorted.get(length).get(0) * sorted.get(length-1).get(0) * sorted.get(length-2).get(0);

    System.out.println(most);
    System.out.println(least);
  }
}