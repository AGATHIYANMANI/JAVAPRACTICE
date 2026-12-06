import java.util.*;
public class vvowels {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String sentence=sc.next();
        int vowel=0;
        int consonent=0;
        for(int i=0;i<sentence.length();i++){
            if(sentence.charAt(i)=='A' ||sentence.charAt(i)== 'E'||sentence.charAt(i)=='I'||sentence.charAt(i)== 'O'||sentence.charAt(i)=='U'||sentence.charAt(i)=='a'||sentence.charAt(i)== 'e'||sentence.charAt(i)=='i'|| sentence.charAt(i)=='o' ||sentence.charAt(i)=='u'){
                vowel++;
            }else{
                consonent++;
            }

        }
        System.out.println("Vowels:"+vowel);
System.out.println("Consonent"+consonent);
    }
    
}
