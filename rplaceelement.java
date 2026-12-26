import java.util.*;

class rplaceelement {
    public int[] replaceElements(int[] arr) {
        int [] values=new int[arr.length];
        for(int i=0;i<arr.length;i++){
            int max=-1;
            for(int j=i+1;j<arr.length;j++){
              if(arr[j]>max){
                max=arr[j];

            }
            }
            values[i]=max;

        }
        return values;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();

        }
        rplaceelement re=new rplaceelement();
        System.out.println(Arrays.toString(re.replaceElements(arr)));

    }
}



            
