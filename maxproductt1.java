import java.io.*;

class maxproductt1 {
    public void maxProduct(int n,BufferedWriter bw) throws IOException {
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
        bw.write("MAXIMUM:"+max);
    }

    public static void main(String[] args) throws IOException{
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(System.out));
        int n = Integer.parseInt(br.readLine());
        maxproductt1 so = new maxproductt1();
        so.maxProduct(n,bw);
        bw.flush();
        
        
    }
}