import java.util.*;
public class Q26_BinarySearch {
    static int search(int[] a, int x, int l, int r) {
        if (l > r) return -1;
        int mid = l + (r - l) / 2;
        if (a[mid] >= x) {
            int left = search(a, x, l, mid - 1);
            return left != -1 ? left : (a[mid] == x ? mid : -1);
        }
        return search(a, x, mid + 1, r);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), x = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        System.out.println(search(a, x, 0, n - 1));
    }
}
