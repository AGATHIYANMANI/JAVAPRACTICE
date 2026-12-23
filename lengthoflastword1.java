import java.io.*;
class lengthoflastword1 {
    public int lengthOfLastWord(String s) {
        int count=0;
        for(int i=s.length()-1;i>=0;i--){
            if(s.charAt(i)==' ' && count!=0){
                return count;
            }
           if(s.charAt(i)==' '&& count==0){
            continue;
           }else{
            count++;
        }
        }
        return count;
   
    }
    public static void main(String[] args) throws IOException{
       BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
       BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(System.out));
        String s=br.readLine();
        lengthoflastword lw=new lengthoflastword();
        bw.write(String.valueOf(lw.lengthOfLastWord(s)));
        bw.flush();
    }
}