import java.util.*;
class primset {
    public int countPrimeSetBits(int left, int right) {
        int count = 0;

        for (int i = left; i <= right; i++) {
            int n = i;
            int ccount = 0;

            while (n > 0) {
                int last = n % 2;
                n /= 2;

                if (last == 1) {
                    ccount++;
                }
            }

            int flag = 0;

            for (int j = 2; j < ccount; j++) {
                if (ccount % j == 0) {
                    flag++;
                    break;
                }
            }

            if (ccount > 1 && flag == 0) {
                count++;
            }
        }

        return count;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int left=sc.nextInt();
        int right=sc.nextInt();
        primset pt=new primset();
        System.out.println(pt.countPrimeSetBits(left,right));
    }
}