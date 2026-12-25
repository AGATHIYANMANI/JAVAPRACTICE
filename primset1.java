import java.io.*;
class primset1 {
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
    public static void main(String[] args) throws IOException{
       BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
       BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(System.out));
        int left=Integer.parseInt(br.readLine());
        int right=Integer.parseInt(br.readLine());
        primset pt=new primset();
        bw.write(String.valueOf(pt.countPrimeSetBits(left,right)));
        bw.flush();
    }
}