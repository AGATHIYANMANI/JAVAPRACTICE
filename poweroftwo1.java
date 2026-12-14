import java.io.*;
public class poweroftwo1 {
    public boolean isPowerOfTwo(int n) {
        if(n <= 0) {
            return false;
        }
        for(int i = 0; i < 31; i++) {
            int pow = (int)Math.pow(2, i);
            if(pow == n) {
                return true;
            }
            else if(pow > n) {
                return false;
            }
        }
        return false;
    }
    public static void main(String[] args) throws IOException{
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(System.out));
        int n=Integer.parseInt(br.readLine());
        poweroftwo1 pt=new poweroftwo1();
       bw.write("The number is power of 2 or not:"+pt.isPowerOfTwo(n));
       bw.flush();
    }
}

