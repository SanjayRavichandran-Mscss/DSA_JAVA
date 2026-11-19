public class DynamicArrayImplementation {
    int arr[];
    int size;
    int capacity;

    DynamicArrayImplementation(int capacity){
        arr = new int[capacity];
        this.capacity = capacity;
        size = 0;
    }
void resize(){
        capacity = 2* capacity;
        int[] newArr = new int[capacity];
        for(int i =0;i<size;i++){
            newArr[i] = arr[i];
        }
        arr=newArr;
}

public void insertElement(int index,int element){
        if(index<0 || index>size){
            System.out.println("Invalid Index or Index out of bound");
            return;
        }

        if(size>=capacity){
            resize();
        }
        for(int i = size;i>index;i--){
            arr[i] = arr[i-1];
        }
        arr[index] = element;
        size++;
}

public void display(){
        for(int i = 0;i<size;i++){
            System.out.println(arr[i]);
        }
        System.out.println();
}

public void getSize(){
        System.out.println("Array Size:"+size);
}
public void getCapacity(){
        System.out.println("Array Capacity:"+capacity);
}

public static void main(String[] args){
        DynamicArrayImplementation dynamicarray = new DynamicArrayImplementation(5);
        dynamicarray.insertElement(0,10);
        dynamicarray.insertElement(1,20);
          dynamicarray.insertElement(2,30);
    dynamicarray.insertElement(3,40);
    dynamicarray.insertElement(4,50);
    dynamicarray.insertElement(5,60);
    dynamicarray.insertElement(6,70);
    dynamicarray.insertElement(7,80);
    dynamicarray.insertElement(8,90);
    dynamicarray.insertElement(9,100);
    dynamicarray.insertElement(10,110);





    dynamicarray.display();
    dynamicarray.getSize();
    dynamicarray.getCapacity();

}



}
