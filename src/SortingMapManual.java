import java.util.*;
public class SortingMapManual {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter number of pairs: ");
        int n = in.nextInt();
        System.out.println("Enter the pairs (x y): ");
        int[] arr = new int[n * 2];
        for (int i = 0; i < n * 2; i++) {
            arr[i] = in.nextInt();
        }
        Map<Integer, List<Integer>> map = new TreeMap<>();
        for (int i = 0; i < n * 2; i = i + 2) {
            int key = arr[i];
            int value = arr[i + 1];
            if (map.containsKey(key)) {
                map.get(key).add(value);
            } else {
                List<Integer> newList = new ArrayList<>();
                newList.add(value);
                map.put(key, newList);
            }
        }
        for (int key : map.keySet()) {
            List<Integer> values = map.get(key);
            Collections.sort(values);
            for (int val : values) {
                System.out.print(key + " " + val + " ");
            }
        }
    }
}
