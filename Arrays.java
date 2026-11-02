public class Arrays {
    private int[] arr;
    private int size;
    private int capacity;

    public  Arrays(int capacity){
        this.capacity = capacity;
        arr = new int[capacity];
        size = 0;
    }

    public void insertArray(int index,int element){
        if(index<0 || index>size){
            System.out.println("Invalid Index");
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

    public void displayArray(){
        if(size==0){
            System.out.println("Array is Empty");
            return;
        }
        for(int i = 0;i<size;i++){
            System.out.println(arr[i]+" ");
        }
        System.out.println();

    }

void resize(){
        capacity = 2 * capacity;
        int[] newArr = new int[capacity];
        for(int i = 0;i<size;i++){
            newArr[i]= arr[i];
        }
        arr = newArr;
}

public void getCapacity(){
        System.out.println("Capacity :"+capacity);
}
public void getSize(){
        System.out.println("Size :"+size);
}



//************************************************************
//************************************************************

public int accessAnElementbyIndex(int index){
        if(index<0 || index>=size){
            System.out.println("Invalid Index or Out of Bound");
            return -1;
        }

      System.out.println("Element by Index value "+index+" is : "+arr[index]);
        return arr[index];

}

public void updateAnElement(int index,int element){
        if(index<0|| index>=size){
            System.out.println("Invalid Index or Out of Bound");
            return;
        }
        arr[index] = element;
        System.out.println(arr[index] + " Updated Successfully at the index "+ index);
}

public int linearSearch(int element){
        for(int i =0;i<size;i++){
            if(arr[i] == element){
                System.out.println("Linear Search First Occurrence : "+i);
                return i;
            }
        }
    System.out.println("Linear Search Not Found ");
    return -1;
}

public void insertAnElement(int index,int element){
        if(index<0 || index>=size){
            System.out.println("Invalid Index or Out of Bound");
        }
        for(int i = size;i>index;i--){
            arr[i] = arr[i-1];
        }
        arr[index] = element;
        size++;
}

public void deleteAnElement(int index){
if(index<0 || index>=size){
    System.out.println("Invalid Index or Out of Bound");
    return;
}
for(int i =index;i<size-1;i++){
    arr[i] = arr[i+1];
}
size--;
return;
}

public void reverseAnArrayInPlace(){

        int start = 0;
        int end = size-1;
        while(start<end){

            int temp = arr[start];
            arr[start] = arr[end];
            arr[end]=temp;

            start++;
            end--;
        }

        for(int i =0;i<size;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();

}

public void findMinimumAndMaximum(){
 int min =    Integer.MAX_VALUE;
 int max = Integer.MIN_VALUE;

    for(int i = 0;i<size;i++){
        if(arr[i]<min){
            min = arr[i];
        }else if(arr[i]>max){
            max = arr[i];
        }
}
    System.out.println("Max: "+max);
    System.out.println("Min: "+min);

}

public void countEvenOddNumbers(){
        int oddCount = 0;
        int evenCount = 0;
        for(int i = 0;i<size;i++){
            if(arr[i] % 2==0){
                evenCount++;
            }else{
                oddCount++;
            }
        }
        System.out.println("Even Count : "+evenCount);
        System.out.println("Odd Count : "+oddCount);
}

public void findSecondLargest(){
        int max = Integer.MIN_VALUE;
        int secondLargest = Integer.MAX_VALUE;
        for(int i = 0;i<size;i++){
            if(arr[i]>max){
                secondLargest = max;
                max = arr[i];
            }else if(arr[i] > secondLargest && arr[i]<max){
                secondLargest = arr[i];

            }
        }
        System.out.println("Second Largest : " + secondLargest);
}

public void moveZerosToTheEnd(){
     for(int i = 0;i<size;i++){
         for(int j = i;j<size-1;j++){
             if(arr[j] == 0){
                 int temp = arr[j];
                 arr[j] = arr[j+1];
                 arr[j+1] = temp;
             }

         }
         System.out.print(arr[i]+" ");

     }
}

public void moveZerosToTheEndOptimized(){
        int j = 0;
        for (int i = 0;i<size;i++){
            if(arr[i]!=0){
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j]=temp;
                j++;
            }
        }
        for(int i = 0;i<size;i++){
            System.out.print(arr[i]+" ");
        }
}

public void rotateAnArrayRightbyK(int k){
    int start ;
    int end;
    int temp;


//    Reverse a complete array
    start = 0;
    end=size-1;
    while( start < end){
       temp =  arr[start];
       arr[start] = arr[end];
       arr[end] = temp;

       start++;
       end--;
    }

//    Reverse a arrayfrom start to till K
    start = 0;
    end = k -1;   //3 - 1
    while(start<end){
        temp = arr[start];
        arr[start] = arr[end];
        arr[end] = temp;

        start++;
        end--;
    }

    start = k;  //2
    end = size-1;
    while(start < end){
        temp = arr[start];
        arr[start] = arr[end];
        arr[end] = temp;

        start++;
        end--;

    }


  for(int i = 0;i<size;i++){
      System.out.print(arr[i]+" ");
  }

}


    public static void main(String[] args){
    Arrays arrays = new Arrays(3);

    arrays.insertArray(0,10);
    arrays.insertArray(1,0);
    arrays.insertArray(2,0);
    arrays.insertArray(3,0);
    arrays.insertArray(4,0);
    arrays.insertArray(5,90);
    arrays.insertArray(6,85);


    arrays.displayArray();
    arrays.getCapacity();
    arrays.getSize();
    arrays.accessAnElementbyIndex(4);
    arrays.updateAnElement(2,150);
    arrays.displayArray();
    arrays.linearSearch(20);
    arrays.insertAnElement(2,500);
    arrays.displayArray();
    arrays.deleteAnElement(2);
    System.out.println("After Delete");
    arrays.displayArray();
    System.out.println("Reverse An Element in place");
    arrays.reverseAnArrayInPlace();
    arrays.findMinimumAndMaximum();
    arrays.countEvenOddNumbers();
    arrays.findSecondLargest();
    System.out.println("Moving Zeros to the End");
    arrays.moveZerosToTheEnd();
    System.out.println();
    System.out.println("Moving Zeros to the End (Optimized)");
    arrays.moveZerosToTheEndOptimized();
    System.out.println();
    System.out.println("Rotate an Array Right by K");
    arrays.rotateAnArrayRightbyK(3);


    }
}
