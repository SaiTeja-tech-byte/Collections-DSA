package LIST;
import java.util.*;

public class CommonElements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // First list input
        System.out.print("Enter size of first list: ");
        int n1 = sc.nextInt();
        ArrayList<Integer> list1 = new ArrayList<>();
        System.out.println("Enter elements of first list:");
        for (int i = 0; i < n1; i++) {
            list1.add(sc.nextInt());
        }

        // Second list input
        System.out.print("Enter size of second list: ");
        int n2 = sc.nextInt();
        ArrayList<Integer> list2 = new ArrayList<>();
        System.out.println("Enter elements of second list:");
        for (int i = 0; i < n2; i++) {
            list2.add(sc.nextInt());
        }

        // Find common elements
        ArrayList<Integer> common = new ArrayList<>(list1);
        common.retainAll(list2);

        // Output
        System.out.println("Common elements: " + common);

        sc.close();
    }
}
