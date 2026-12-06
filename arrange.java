import java.util.*;

public class arrange {
   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int n = sc.nextInt();
      String num = "" + n;
      int[] arr = new int[num.length()];
      for (int i = 0; i < num.length(); i++) {
         char s = num.charAt(i);
         int con = (int) s - '0';
         arr[i] = con;

      }
      int even = 0;
      int odd = 0;
      for (int j = 0; j < num.length(); j++) {
         if (j % 2 == 0) {
            even++;
         } else if (j % 2 == 1) {
            odd++;
         }
      }
      if (odd == even) {

        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));
      }else{
         Arrays.sort(arr);
         int l=0;
         int r=num.length()-1;
         while(l<r){
            int temp=arr[l];
            arr[l]=arr[r];
            arr[r]=temp;
            l++;
            r--;
         }
         System.out.println(Arrays.toString(arr));
         
       }
      }
      
   }
