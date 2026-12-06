import java.util.*;
public class ppalindrom {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String sentence=sc.next();
        String temp=sentence;
        String dup="";
        for(int i=sentence.length()-1;i>=0;i--){
            char find=sentence.charAt(i);
            dup+=find;
        }
        if(temp.equals(dup)){
        System.out.println("Palindrom");

    }
    else{
        System.out.println("not palindrom");
    }
    
}
}
