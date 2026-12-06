import java.util.*;
public class duplicaate {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String sen=sc.next();
        int count=0;
        for(int i=0;i<sen.length()-1;i++){
            for(int j=i+1;j<sen.length();j++){
             if(sen.charAt(i)==sen.charAt(j)){
                count++;
                System.out.println(sen.replace(sen.charAt(i),''));

             }
            
            }
            
        }
        System.out.println("Count:"+count);
    }
    
}
