import java.util.*;

class maxproductt {
    public int maxProduct(int n) {
        int[] a = new int[10];
        int last = 0;
        int i = 0;
        int max = 0;
        int count = 0;
        while (n > 0) {
            last = n % 10;
            n /= 10;
            a[i] = last;
            i++;
        }
        for (int k = 0; k < i; k++) {
            for (int j = k + 1; j < i; j++) {
                int product = a[k] * a[j];
                if (product > max) {
                    max = product;
                }
            }
        }
        return max;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        maxproductt so = new maxproductt();
        System.out.println(so.maxProduct(n));
        sc.close();
    }
}