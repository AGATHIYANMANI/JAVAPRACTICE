
import java.io.*;
public class perfectsquar1{
  
    public boolean isPerfectSquare(int num) {
        long result=0;
        int i=0;
    
        while(result<num){
           result=(long)i*i;
           i++;
           if(result==num){
              return true;
           }
        }
        
       
          return false;  
        }
        public static void main(String[] args) throws IOException{
            BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
            BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(System.out));
                int num=Integer.parseInt(br.readLine());
                perfectsquar1 ps=new perfectsquar1();
                bw.write(String.valueOf(ps.isPerfectSquare(num)));
                bw.flush();
            
        }
    
}
