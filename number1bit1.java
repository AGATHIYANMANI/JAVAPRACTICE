import java.io.*;
class number1bit1 {
    public int hammingWeight(int n) {
        int[] carr=new int[32];
        int count=0;
        int i=0;
        while(n>0){
            int last=n%2;
            carr[i]=last;
            n/=2;
            i++;

        }
        for(int j=0;j<i;j++){
            if(carr[j]==1){
                count++;
            }
        }
        return count;
    }
    public static void main(String[] args) throws IOException{
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(System.out));
        int n=Integer.parseInt(br.readLine());
        number1bit1 nb=new number1bit1();
        bw.write(String.valueOf(nb.hammingWeight(n)));
        bw.flush();
    }
}