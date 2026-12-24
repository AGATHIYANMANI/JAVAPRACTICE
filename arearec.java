import java.util.Scanner;

class arearec {
    public int computeArea(int ax1, int ay1, int ax2, int ay2, int bx1, int by1, int bx2, int by2) {
        int areaa=(ax2-ax1)*(ay2-ay1);
        int areab=(bx2-bx1)*(by2-by1);
        int max1=Math.max(ax1,bx1);
        int max2=Math.max(ay1,by1);
        int min1=Math.min(ax2,bx2);
        int min2=Math.min(ay2,by2);;
    
        int r1=min1-max1;
        int r2=min2-max2;
        int rr1=0;
        int rr2=0;
        if(r1>0){
            rr1=r1;
        }else{
            rr1=0;
        }
         if(r2>0){
            rr2=r2;
        }else{
            rr2=0;
        }   
int ress=areaa+areab-(rr1*rr2);
return ress;
        
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int ax1=sc.nextInt();
        int ay1=sc.nextInt();
        int ax2=sc.nextInt();
       int ay2=sc.nextInt();
        int bx1=sc.nextInt();
         int by1=sc.nextInt();
          int bx2=sc.nextInt();
           int by2=sc.nextInt();
arearec ac=new arearec();;
System.out.println(ac.computeArea(ax1,ay1,ax2,ay2,bx1,by1,bx2,by2));
    }
}