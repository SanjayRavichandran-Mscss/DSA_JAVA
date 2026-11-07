
public class Arrays {
    private int[] arr;
    private int size;
    private int size2;
    private int capacity;
    private int capacity2;
    private int[] arr2;

    public  Arrays(int capacity,int capacity2){
        this.capacity = capacity;
        this.capacity2 = capacity2;
        arr = new int[capacity];
        arr2 = new int[capacity2];
        size = 0;
        size2=0;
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

    public void insertArray2(int index, int element){

        if(index < 0 || index > size2){
            System.out.println("Invalid Index");
            return;
        }

        if(size2 >= capacity2){
       resize();
        }

        for(int i = size2; i > index; i--){
            arr2[i] = arr2[i-1];
        }

        arr2[index] = element;
        size2++;
    }

    public void displayArray(){
        if(size==0){
            System.out.println("Array is Empty");
            return;
        }
        for(int i = 0;i<size;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();

    }

    void resize(){

        capacity = 2 * capacity;
        capacity2 = 2 * capacity2;

        int[] newArr = new int[capacity];
        int[] newArr2 = new int[capacity2];

        for(int i = 0; i < size; i++){
            newArr[i] = arr[i];
        }

        for(int i = 0; i < size2; i++){
            newArr2[i] = arr2[i];
        }

        arr = newArr;
        arr2 = newArr2;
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


public void displayArray2(){
        if(size==0){
            System.out.println("Array2 is Empty");
            return;
        }
        for(int i = 0;i<size2;i++){
            System.out.print(arr2[i]+" ");
        }
        System.out.println();

    }

public void mergeTwoArrayAndSort(){
    int[] mergedArray = new int[size+size2];
    int k = 0;

    for(int i = 0;i<size;i++){
        mergedArray[k++] = arr[i];
    }
    for(int j = 0;j<size2;j++){
        mergedArray[k++] = arr2[j];

    }
//sorting the merged array
    for(int i = 0;i<size+size2;i++){
        for(int j = i+1;j<size+size2;j++){
            if(mergedArray[i]>mergedArray[j]){
                int  temp = mergedArray[i];
                mergedArray[i] = mergedArray[j];
                mergedArray[j]=temp;

            }
        }
        System.out.print(mergedArray[i]+" ");
    }
    }

public void removeDuplicatesFromSortedArray(){
//        Sorting Array 2 using Two pointers
    System.out.println("sorted Array :");
    if (size2 == 0) {
        System.out.println("Array is empty");
        return;
    }
    for(int i = 0;i<size2;i++){
        for(int j = i+1;j<size2;j++){
            if(arr2[i]>arr2[j]){
                int temp = arr2[i];
                arr2[i] = arr2[j];
                arr2[j] = temp;
            }
        }
        System.out.print(arr2[i]+" ");

    }
    System.out.println();
    System.out.println("Duplicate Removed Array");

int i = 0;
       for(int j = i+1;j<size2;j++){
           if(arr2[i]!=arr2[j]){
               i++;
               arr2[i] = arr2[j];

           }
       }
    size2=i+1;

    for(i = 0;i<size2;i++){
    System.out.print(arr2[i]+" ");
    }

}

public void array2capacity(){
System.out.println(capacity2);
}

public void twoSuminSortedArray(int target){
for(int i = 0;i<size2;i++){
   for(int j = i+1;j<size2;j++){
       if(arr2[i]+arr2[j]==target){
           System.out.print(i+" "+j);
           return;
       }
   }
}
    System.out.print("Two sum Not Found!");
    return;


}

public void  maximumSumOfSubarrayOfSizeKBruteForce(int k){
        int sum = 0;
        int max = Integer.MIN_VALUE;
for(int i = 0;i<=size2-k;i++){
    sum = 0;
    for(int j = i;j<i+k;j++){
        sum += arr2[j];
    }
    if(sum>max){
        max = sum;
    }

}
    System.out.print(max);

}

public void maximumSumOfSubarrayOfSizeKSlidingWindow(int k){
        int sum = 0;
        int max = Integer.MIN_VALUE;

//        calculate sum for first window
    for(int i = 0;i<k;i++){
        sum +=arr2[i];
    }
max = sum;
//    Slide the  Window
    for(int i = k;i<size2;i++){
        sum = sum - arr2[i-k]+arr2[i];
        if(max<sum){
            max = sum;
        }
    }

    System.out.print(max);
//    System.out.print(Math.max(max,sum));
}

public void minimumSumofSubarrayofSizeKSlidingWindow(int k) {
        int min = Integer.MAX_VALUE;
        int sum = 0;

//        Finding First Window sum
    for(int i = 0;i<k;i++){
        sum +=arr2[i];
    }
    min = sum;

//    Sliding the Window and find the Sum for Current Window
    for(int i = k;i<size2;i++){
        sum = sum - arr2[i-k] + arr2[i];
        if(sum<min){
            min = sum;
        }
    }



    System.out.print(min);

}

public void averageofEverySubarrayofSizeK(int k){
    int average =0;
    int sum = 0;

//    First Window Average Finding
    for(int i = 0;i < k ; i++){
            sum +=arr2[i];
            average = sum/k;
    }

    System.out.print(average+" ");

//    Sliding Window to Next SubArray
//    Next Window Average Finding and Slide the Window
    for(int i = k ; i<size2 ; i++){
        sum = sum - arr2[i-k] + arr2[i];
        average = sum/k;
        System.out.print(average+" ");

    }



}

public void firstNegativeNumberinEveryWindowofSizeK(int k) {

        int[] array = {1, -3, -4, 20, -9, 33, 10, 22, -56};

        System.out.print("Array With Negative Value: ");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }

        System.out.println();
        System.out.print("First Negative Numbers From Every Window: ");

        int firstNegative;

        // First Window
        for (int i = 0; i < k; i++) {
            if (array[i] < 0) {
                System.out.print(array[i] + " ");
                break;
            }
        }

        // Remaining Windows
        for (int i = 1; i <= array.length - k; i++) {

            firstNegative = 0;

            for (int j = i; j < i + k; j++) {

                if (array[j] < 0) {
                    firstNegative = array[j];
                    break;
                }
            }

            System.out.print(firstNegative == 0 ? "No Negative " : firstNegative + " ");
        }
    }

public void rangeSumQueriesUsingPrefixSums() {

        int[] array = {2, 4, 6, 8, 10};
        int[] prefix = new int[array.length];

        // Prefix Sum Construction
        prefix[0] = array[0];

        for(int i = 1; i < array.length; i++) {
            prefix[i] = prefix[i-1] + array[i];
        }

        // Multiple Queries
        int[][] queries = {
                {0, 2},
                {1, 3},
                {2, 4}
        };

        // Process Queries
        for(int i = 0; i < queries.length; i++) {

            int l = queries[i][0];
            int r = queries[i][1];

            int sum;

            if(l == 0) {
                sum = prefix[r];
            } else {
                sum = prefix[r] - prefix[l-1];
            }

            System.out.println("Query " + (i+1) + ": " + sum);
        }
    }

public void maximumSubarraySumKadanesAlgorithm(){
        int[] array = {-2 ,1 ,-3, 4 ,-1, 2, 1 ,-5, 4,};
        int currentSum = 0;
        int maxSum = Integer.MIN_VALUE;
        for(int i = 0;i<array.length;i++){
            currentSum +=array[i];
            if(currentSum>maxSum){
              maxSum = currentSum;
            }

            if(currentSum<0){
                currentSum=0;
            }
        }
        System.out.println(maxSum);
    }

public void productofArrayExceptSelf(){
        int[] array = {1, 2 ,3 ,4};
        int pre = 1;
        int post = 1;
        int[] result = new int[array.length];
        for(int i = 0 ; i<array.length; i++){
            result[i] = 1;
        }
        for(int i = 0 ;i<array.length;i++){
            result[i] *= pre;
            pre *=array[i];
        }
        for(int i = array.length-1;i>=0;i--){
            result[i] *= post;
            post *=array[i];
        }
        for(int i = 0 ; i < array.length;i++){
        System.out.print(result[i]+" ");
            }
    }


public void maximumAverageSubarrayUsingSlidingWindow(int k){

        int[] array = {1,12,-5,-6,50,3};
        double maxAverage = Integer.MIN_VALUE;
        double currentAverage = 0;
        int sum =0;
        for(int i = 0;i<k;i++){
            sum+=array[i];
        }

        for(int i = k;i<array.length;i++){
            currentAverage = (double) sum/k;
            if(currentAverage>maxAverage){
                maxAverage = currentAverage;
            }
            sum = sum - array[i-k] + array[i];
        }

    System.out.println(maxAverage);

}

public void maximumSumofSubarrayofLengthatLeast1_KadanesAlgorithm(){
int[] array = {2, -1, 3, -4, 5};
int currentSum = 0;
int maxSum = Integer.MIN_VALUE;
for(int i = 0 ; i < array.length;i++){
    currentSum +=array[i];
    if(currentSum>maxSum){
        maxSum = currentSum;
    }
    if(currentSum<0){
        currentSum = 0;
    }

}
System.out.print(maxSum);
    }

public void findtheEquilibriumIndexPrefixSum(){

        int[] array = {1, 3, 5, 2, 2};

        int[] prefix = new int[array.length];

        prefix[0] = array[0];

        // Construct Prefix Sum
        for(int i = 1; i < array.length; i++){
            prefix[i] = prefix[i-1] + array[i];
        }

        int totalSum = prefix[array.length-1];

        // Find Equilibrium Index
        for(int i = 0; i < array.length; i++){

            int sumLeft = 0;
            int sumRight = 0;

            if(i > 0){
                sumLeft = prefix[i-1];
            }

            sumRight = totalSum - prefix[i];

            if(sumLeft == sumRight){
                System.out.println("Equilibrium Index: " + i);
                System.out.println("Left Sum: " + sumLeft);
                System.out.println("Right Sum: " + sumRight);
                return;
            }
        }

        System.out.println("Equilibrium Index Not Found");
    }

public void findtheFirstOccurrenceofTargetUsingBinarySearch(int target){

        int[] array = {2, 4, 4, 4, 6, 8, 10};

        int low = 0;
        int high = array.length - 1;

        int result = -1;

        while(low <= high){

            int mid = low + (high-low)/2;

            if(array[mid] == target){

                result = mid;
                high = mid - 1;

            }
            else if(array[mid] < target){

                low = mid + 1;

            }
            else{

                high = mid - 1;

            }
        }

        System.out.println("First Occurrence: " + result);
    }

public void productofArrayExceptSelfTry(){
        int[] nums = {2,3,1,4,5};
        int[] result = new int[nums.length];
        int pre = 1;
        int post = 1;
        for(int i = 0 ; i < nums.length;i++){
            result[i] = 1;
        }

        for(int i = 0 ; i <nums.length;i++){
            result[i] *= pre;
            pre*=nums[i];
//            System.out.println(result[i]+" ");
        }
        for(int i = nums.length-1;i>=0;i--){
            result[i] *=post;
            post*=nums[i];
        }

for(int i = 0 ;i<nums.length;i++){
    System.out.print(result[i]+" ");
}
}


    public void threeSum() {

        int[] nums = {-1, 0, 1, 2, -1, -4};

        // Step 1: Sort the array using Bubble Sort
        for (int i = 0; i < nums.length - 1; i++) {

            for (int j = 0; j < nums.length - i - 1; j++) {

                if (nums[j] > nums[j + 1]) {

                    int temp = nums[j];
                    nums[j] = nums[j + 1];
                    nums[j + 1] = temp;
                }
            }
        }

        // Step 2: Three Sum using Two Pointers
        for (int i = 0; i < nums.length - 2; i++) {

            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            int left = i + 1;
            int right = nums.length - 1;

            while (left < right) {

                int sum = nums[i] + nums[left] + nums[right];

                if (sum == 0) {

                    System.out.println(
                            nums[i] + " " +
                                    nums[left] + " " +
                                    nums[right]
                    );

                    left++;
                    right--;

                    while (left < right &&
                            nums[left] == nums[left - 1]) {
                        left++;
                    }

                    while (left < right &&
                            nums[right] == nums[right + 1]) {
                        right--;
                    }
                }
                else if (sum < 0) {
                    left++;
                }
                else {
                    right--;
                }
            }
        }
    }
    public static void main(String[] args){
    Arrays arrays = new Arrays(3,5);

    arrays.insertArray(0,10);
    arrays.insertArray(1,0);
    arrays.insertArray(2,0);
    arrays.insertArray(3,0);
    arrays.insertArray(4,0);
    arrays.insertArray(5,90);
    arrays.insertArray(6,85);
    arrays.insertArray(6,40);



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
    System.out.println();
    arrays.insertArray2(0,10);
    arrays.insertArray2(1,40);
    arrays.insertArray2(2,5);
    arrays.insertArray2(3,4);
    arrays.insertArray2(4,38);
    arrays.insertArray2(5,10);
    arrays.insertArray2(6,5);
    arrays.insertArray2(7,38);
    arrays.insertArray2(8,40);
    arrays.insertArray2(1,10);
    System.out.print("Array 1 : ");
    arrays.displayArray();
    System.out.print("Array 2 : ");
    arrays.displayArray2();
    System.out.println("Merge Two Sorted Array");
    arrays.mergeTwoArrayAndSort();
    System.out.println();
    System.out.println("Remove Duplicate from Sorted Array");
    arrays.removeDuplicatesFromSortedArray();
    System.out.println();
    System.out.println("Array 2 Capacity");
    arrays.array2capacity();
    System.out.println("Two Sum in Sorted Array:");
    arrays.twoSuminSortedArray(78);
    System.out.println();
    System.out.print("Array 2 : ");
    arrays.displayArray2();
    System.out.print("Maximum Sum Of Subarray Of Size K (Brute Force Method): ");
    arrays.maximumSumOfSubarrayOfSizeKBruteForce(3);
    System.out.println();
    System.out.print("Maximum Sum Of Subarray Of Size K (Sliding Window Method-Optimized): ");
    arrays.maximumSumOfSubarrayOfSizeKSlidingWindow(3);

        System.out.println();
        System.out.print("Minimum Sum Of Subarray Of Size K (Sliding Window Method-Optimized): ");
        arrays.minimumSumofSubarrayofSizeKSlidingWindow(3);
        System.out.println();
        System.out.print("Average Of Every Subarray Of Size K (Sliding Window Method-Optimized): ");
        arrays.averageofEverySubarrayofSizeK(3);
        System.out.println();
        System.out.print("First Negative Number in Every Subarray Of Size K (Sliding Window Method-Optimized)");
        arrays.firstNegativeNumberinEveryWindowofSizeK(3);
        System.out.println();
        System.out.println(" Range Sum Queries Using Prefix Sums");
        arrays.rangeSumQueriesUsingPrefixSums();
        System.out.println();
        System.out.println("Maximum Subarray Sum Kadanes Algorithm");
        arrays.maximumSubarraySumKadanesAlgorithm();
        System.out.println();
        System.out.println("Product of Array Except Self");
        arrays.productofArrayExceptSelf();

        System.out.println();
        System.out.println("Sliding Window Technique:");
        System.out.println("Maximum Average Subarray Using Sliding Window");
        arrays.maximumAverageSubarrayUsingSlidingWindow(4);
        System.out.println();
        System.out.println("MaximumSumofSubarrayofLengthatLeast1_KadanesAlgorithm");
        arrays.maximumSumofSubarrayofLengthatLeast1_KadanesAlgorithm();
        System.out.println();
        System.out.println("findtheEquilibriumIndexPrefixSum");
        arrays.findtheEquilibriumIndexPrefixSum();
        System.out.println();
        System.out.println("findtheFirstOccurrenceofTargetUsingBinarySearch");
        arrays.findtheFirstOccurrenceofTargetUsingBinarySearch(4);
        System.out.println();
        System.out.println("productofArrayExceptSelfTry");
        arrays.productofArrayExceptSelfTry();
        System.out.println();
        System.out.println("Three Sums : ");
        arrays.threeSum();
    }
}
