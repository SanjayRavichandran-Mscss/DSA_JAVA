import java.sql.SQLOutput;

public class StringPractice {

    public void ReverseString(String str) {

        char[] arr = str.toCharArray();

        int left = 0;
        int right = arr.length - 1;

        while (left < right) {

            char temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }

        System.out.println(arr);
    }





    public static void main(String[] args){
    StringPractice strobj = new StringPractice();
    strobj.ReverseString("computer");
}
}