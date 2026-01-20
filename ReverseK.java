
// Online Java Compiler
// Use this editor to write, compile and run your Java code online
import java.util.*;

class ReverseK {
    public static void main(String[] args) {
        int arr[] = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };
        LinkedList<Integer> list = new LinkedList<>();// using predefined linkedlist for list
        Scanner in = new Scanner(System.in);
        System.out.println("enter the value for k rotations");
        int k = in.nextInt();
        if (k <= 0 || k > arr.length) {
            System.out.println("invalid k value");
            return;
        } else {

            for (int i : arr) {
                list.add(i);
            }

            for (int i = 0; i < list.size(); i = i + k) {
                if (i + k <= list.size()) // special case
                    Collections.reverse(list.subList(i, i + k));// reversing using collections framework
            }
            System.out.println(list);
        }

    }
}