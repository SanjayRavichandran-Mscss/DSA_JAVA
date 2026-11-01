public class ArrayImplementation {
private int[] arr;
private int size;
private int capacity;

public ArrayImplementation(int capacity){
    this.capacity = capacity;
    arr = new int[capacity];
    size = 0;
}

public void insertElement(int index, int element){
if(size>=capacity || index<0 || index>size){
    System.out.println("Invalid Index or Array is full");
 return;
}
for(int i = size;i>index;i--){
    arr[i] = arr[i-1];
}
arr[index]=element;
size++;
}

public void updateElement(int index,int element){
    if(index<0 || index>=size){
        System.out.println("Invalid Index Value");
        return;
    }
    arr[index] = element;
    return;

}

public void deleteElement(int index){
    if(index<0 || index>=size){
        System.out.println("Invalid Index");
        return;
    }
    for(int i =index ; i<size-1;i++){
        arr[i] = arr[i+1];
    }
    size--;
    return;
}

public void getByindex(int index){
    if(index<0 || index>=size){
        System.out.println("Invalid Index");
    }
    System.out.println("Get Element by Index: "+arr[index]);
}

public int search(int element){
    for(int i =0;i<size;i++){
        if(arr[i]==element){
            System.out.println("Search Found at " + i);
 return i;
        }

    }

    System.out.println("Search Not found");
    return -1;
}

public int getSize(){
//System.out.println("Array Size : " + size);
    return size;
}

public void getCapacity(){
    System.out.println("Array Capacity : "+ capacity);
}


public void display(){
    for(int i = 0;i<size;i++){
        System.out.println(arr[i]+" ");
    }
    System.out.println();
}

public static void main(String[] args){
    ArrayImplementation array = new ArrayImplementation(10);
    array.insertElement(0,34);
    array.insertElement(1,23);
    array.insertElement(2,45);
    array.insertElement(3,87);
    array.insertElement(4,100);
    array.insertElement(5,55);
    array.insertElement(6,43);
    array.insertElement(7,21);
    array.insertElement(8,12);
    array.insertElement(9,31);
    array.insertElement(10,200);
    array.display();
//    array.getSize();
    System.out.println("Array Size :" + array.getSize());
    array.getCapacity();

    array.updateElement(2,500);
    System.out.println("After Update");
    array.display();
    array.deleteElement(2);
    System.out.println("After Delete");
    array.display();
    array.getByindex(3);

    array.search(31);
}

}