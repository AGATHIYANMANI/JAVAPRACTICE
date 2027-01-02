import java.io.*;
class nimgame1 {
    public boolean canWinNim(int n) {
        return n % 4 != 0;
    }
    public static void main(String[] args) throws IOException{
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        int n=Integer.parseInt(br.readLine());
        nimgame ng=new nimgame();
        System.out.println(ng.canWinNim(n));
    }
}
