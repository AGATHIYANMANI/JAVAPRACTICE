import java.io.*;
class sumbasek1 {
    public int sumBase(int n, int k) {
        int res=0;
        while(n>0){
            int rem=n%k;
            n/=k;
            res+=rem;
        }
        
        return res;
    }
    public static void main(String[] args) throws IOException{
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(System.out));

        int n=Integer.parseInt(br.readLine());
        int k=Integer.parseInt(br.readLine());
        sumbasek sk=new sumbasek();
        bw.write(String.valueOf(sk.sumBase(n,k)));
        bw.flush();
    }
}