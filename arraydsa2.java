public class arraydsa2 {
    int[] array;
    int capacity;
    int size;
    arraydsa2(int capacity){
        array=new int[capacity];
        this.capacity=capacity;
        size=0;

    }
    void insertion(int index,int elements){
        if(index<0|| index>size||index>size){
            System.out.println("Index out of boundary");
            return;
        }
        for(int j=size;j>index;j--){
            array[j]=array[j-1];
        }
        array[index]=elements;
        size++;

    }
    void delete(int index){
        if(index<0 ||index>=size){
            System.out.println("Index out of boundary");
            return;
        }
        for(int i=index;i<size-1;i++){
            array[i]=array[i+1];
        }
        size--;
    }
    void search(int elements){
        for(int i=0;i<size;i++){
            if(array[i]==elements){
                System.out.println("Index:"+ i);
                return;
            }
        }
        System.out.println("Element not found");
    }
    void display(){
        System.out.println("Arrays:");
        for(int i=0;i<size;i++){
            System.out.println(array[i]);
        }

    }
    public static void main(String[] args){
        arraydsa2 a2=new arraydsa2(10);
        a2.insertion(0,10);
        a2.insertion(1,18);
        a2.insertion(2,16);
        a2.insertion(3,20);
        
a2.display();
        a2.delete(1);
        a2.search(20);
a2.display();

    }
}
