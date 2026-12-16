import java.util.*;
class squarex{
    public int mySqrt(int x) {
        int i = 0;

        while ((long)i * i <= x) {
            i++;
        }

        return i-1;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int x=sc.nextInt();
        squarex sq=new squarex();
        System.out.println(sq.mySqrt(x));
    }
}
