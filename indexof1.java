import java.io.*;
class indexof1 {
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
    public static void main(String[] args) throws IOException{
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(System.out));
        String haystack=br.readLine();
        String needle=br.readLine();
        indexof iof=new indexof();
       bw.write(String.valueOf(iof.strStr(haystack,needle)));
       bw.flush();

    }
}