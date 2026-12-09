import java.io.*;

class maxproductt2 {
    public void maxProduct(int n,PrintWriter pw) throws IOException {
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
        pw.write("MAXIMUM:"+max);
    }

    public static void main(String[] args) throws IOException{
       Console cs=System.console();
       PrintWriter pw=new PrintWriter(System.out);
        int n = Integer.parseInt(cs.readLine());
        maxproductt2 so = new maxproductt2();
        so.maxProduct(n,pw);
        pw.flush();
        
        
        
    }
}