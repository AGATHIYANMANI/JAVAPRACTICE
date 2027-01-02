import java.util.*;
class nimgame {
    public boolean canWinNim(int n) {
        return n % 4 != 0;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        nimgame ng=new nimgame();

        System.out.println(ng.canWinNim(n));
    }
}
