public class arraydsa1 {
    int [] arr;
    int capacity=0;
    int size;
    arraydsa1 (int capacity){
        arr=new int[capacity];
        this.capacity=capacity;
        size=0;
    }
    boolean insert(int index,int element){
        if(index <0 || index >= capacity || index > size){
         System.out.println("Invalid index");
         return false;
        }
        for(int i=size;i>index;i--){
            arr[i]=arr[i-1];
        }
        arr[index]=element;
        size++;
        return true;
    }
    void display(){
        System.out.println(size);
        for(int j=0;j<size;j++){
            System.out.println(arr[j]);
        }
    }
    public static void main(String[] args){
        arraydsa1 a1=new arraydsa1(5);
    
        
        a1.insert(0,3);
        a1.insert(1,4);
        a1.display();
    }
}
