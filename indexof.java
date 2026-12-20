import java.util.*;
class indexof {
    public int strStr(String haystack, String needle) {
        int need=needle.length();
        int hay=haystack.length();
    
        String res="";

        for (int i = 0; i <= hay - need; i++) {
            res = "";

            for (int j = i; j < i + need; j++) {
                res += haystack.charAt(j);
            }

            if (res.equals(needle)) {
                return i;
            }
        }

        return -1;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String haystack=sc.nextLine();
        String needle=sc.nextLine();
        indexof iof=new indexof();
        System.out.println(iof.strStr(haystack,needle));

    }
}