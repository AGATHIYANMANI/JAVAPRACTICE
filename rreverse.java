public class rreverse {
    public static void main(String [] args){
        String sentence="hello";
          String result="";
        for(int i=sentence.length()-1;i>=0;i--){
          char find=sentence.charAt(i);
          result+=find;
        }
        System.out.println(result);
    }
}
