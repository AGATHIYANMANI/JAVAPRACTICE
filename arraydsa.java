import java.util.*;
public class arraydsa {
    void insert(int i,int element,int n,int count,int[] a){
        if(count<n){
            for(int j=n;j>i;j--){
                a[j]=a[j-1];
            }
            a[i]=element;
            n++;
            System.out.println(Arrays.toString(a));

        }else{
            System.out.println("index not found");
        }


    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter length of an array");
        int n=sc.nextInt();
        int[] a=new int[n];
        for(int i=0;i<n;i++){
            System.out.println("Enter index "+i +" element:");
            a[i]=sc.nextInt();
        }
        System.out.println("Enter index place to insert the element:");
        int i=sc.nextInt();
        System.out.println("Enter element value:");
        int element =sc.nextInt();
        int count=0;
        for(int aa:a){
            count++;
        }
        arraydsa ad=new arraydsa();
        ad.insert(i, element, n, count, a);

    }



}
