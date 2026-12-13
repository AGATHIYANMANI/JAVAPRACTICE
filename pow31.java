import java.io.*;
public class pow31{
   
    public boolean isPowerOfThree(int n) {
        int cal=0;
        if(n<=0){
            return false;
        }else{
        while(n>1){
            if(n%3!=0){
                return false;
            }
            n/=3;
            cal++;
        }
            
        }
        return true;
        }
        public static void main(String[] args) throws IOException{
            BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
            BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(System.out));
            int n=Integer.parseInt(br.readLine());
            pow31 p3=new pow31();
            bw.write("The number is power of 3 :"+p3.isPowerOfThree(n));
            bw.flush();
        }
    }


