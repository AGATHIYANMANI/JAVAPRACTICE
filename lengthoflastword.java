import java.util.*;
class lengthoflastword {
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
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        lengthoflastword lw=new lengthoflastword();
        System.out.println(lw.lengthOfLastWord(s));
    }
}