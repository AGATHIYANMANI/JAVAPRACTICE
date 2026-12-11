import java.util.*;
import java.io.*;
class fizzbuzz1 {
    public List<String> fizzBuzz(int n) {
        List<String> answer=new ArrayList<>();
        for(int i=1;i<=n;i++){
            if(i%3==0 && i%5==0){
                answer.add("FizzBuzz");
            }
            else if(i%3==0){
                answer.add("Fizz");
            }
            else if(i%5==0){
                answer.add("Buzz");
            }
            else{
                answer.add(String.valueOf(i));
            }
        }
        return answer;
        
    }    public static void main(String[] args) throws IOException{
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(System.out));
        int n=Integer.parseInt(br.readLine());
        fizzbuzz1 fb=new fizzbuzz1();
        bw.write(fb.fizzBuzz(n).toString());
        bw.flush();
       
        
    }
    
}