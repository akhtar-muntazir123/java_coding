import java.util.*;

public class Rec {
    public static void main(String args[]) {
        // printName(5, "Hello");
        // printTo1(5);
        // System.out.println(sumN(5));
        // revStr("Helllo");
        // String s = "madam";
        // char ch[] = s.toCharArray();
        // revStr(0, 4, ch);
        // if (checkRev(0, s.length() - 1, ch) == 1) {
        // System.out.println("palindrome");
        // }
        // fact(5, 1);
        // System.out.println(fibOfN(6 - 1));
        List<Integer> temp = new ArrayList<>();
        int a[] = { 1, 2, 3, 4, 5 };
        subseq(0, a, temp);

    }

    // print all subsequence
    public static void subseq(int index, int a[], List<Integer> temp) {

        // base condition
        if (index == a.length) {
            System.out.println(temp);
            return;
        }

        // -->take the element
        temp.add(a[index]);
        subseq(index + 1, a, temp);

        // --> Do not take the element
        temp.remove(temp.size() - 1);// we are removing the added element here
        subseq(index + 1, a, temp);
    }

    // public static void printName(int a, String name) {
    // if (a < 1)
    // return;
    // System.out.println(name);
    // printName(a - 1, name);
    // }

    // public static void printTo1(int a) {
    // if (a < 1)
    // return;
    // printTo1(a - 1);
    // System.out.print(a + " ");
    // }

    // public static int sumN(int a) {
    // if (a < 1)
    // return 0;
    // return a + sumN(a - 1);
    // }

    // public static void revStr(int l, int r, char s[]) {
    // if (l >= r) {
    // System.out.println(new String(s));
    // return;
    // }
    // char temp = s[l];
    // s[l] = s[r];
    // s[r] = temp;
    // l++;
    // r--;
    // revStr(l, r, s);
    // }

    // public static int checkRev(int l, int r, char s[]) {
    // if (l >= r) {
    // return 1;
    // }
    // if (s[l] != s[r]) {
    // return 0;
    // }
    // l++;
    // r--;
    // return checkRev(l, r, s);
    // }

    // public static void fact(int a, int f) {
    // if (a == 1) {
    // System.out.println("Factorial " + f);
    // return;
    // }
    // fact(a - 1, a * f);
    // }

    // public static int fibOfN(int n) {
    // if (n == 0)
    // return 0;
    // if (n == 1)
    // return 1;
    // return (fibOfN(n - 1) + fibOfN(n - 2));
    // }

}
