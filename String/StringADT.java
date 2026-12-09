import java.sql.SQLOutput;

public class StringPractice {

    public void ReverseStringTwoPointer(String str) {
        System.out.println("Original String : "+ str);
     char[] arr = str.toCharArray();

     int start = 0;
     int end = arr.length-1;
     while(start<end){
         char temp = arr[start];
         arr[start] = arr[end];
         arr[end] = temp;
         start++;
         end--;
     }



//    for(int i = 0  ;i<arr.length;i++){
//    System.out.print(arr[i]);
//    }

//       String revString = new String(arr);
               str = new String(arr);

        System.out.println("Reversed String : "+str);

    }

    public void ReverseStringUsingStringBuilder(String str){
        StringBuilder sb = new StringBuilder(str);
        System.out.println("Original String :"+str);
        sb.reverse();
        System.out.println("Reversed String :"+sb);
    }

    public void palindrome(String str){
        System.out.println("Original string : "+str);
        char[] arr = str.toCharArray();
        int start = 0;
        int end = str.length()-1;
        while(start<end){
                    char temp = arr[start];
                    arr[start] = arr[end];
                    arr[end] = temp;

            start++;
            end--;
        }

        String reverseString = new String(arr);
        if(str.equals(reverseString)){
            System.out.println(str+" is PALINDROME");
        }else{
            System.out.println(str+" is NOT A PALINDROME");
        }

    }

    public void countVowelsandConsonants(String str){
        int vowelsCount=0;
        int consonantsCount =0;
        str.toLowerCase();
        char[] arr = str.toCharArray();
        for(int i = 0 ; i<arr.length;i++){
            if(arr[i]=='a'||arr[i]=='e'||arr[i]=='i' ||arr[i]=='o'|| arr[i]=='u'){
             vowelsCount++;
            }else{
                consonantsCount++;
            }
        }
        System.out.println("Vowels: "+vowelsCount);
        System.out.println("Consonants: "+consonantsCount);
    }

    public void FrequencyofEachCharacter(String str){
        int[] count = new int[26];

        for(int i = 0;i<str.length();i++){
//            int val = str.charAt(i)-97
//            count[val]++;
            count[str.charAt(i)-'a']++;
        }
        for(int i = 0 ; i<26;i++){
            if(count[i]>0){
                System.out.println((char)(i+'a')+" : "+count[i]);
            }
        }
    }

    public void FrequencyofEachCharacterWithSameOrder(String str){
    int[] count = new int[26];
    for(int i = 0 ; i <str.length();i++){
        count[str.charAt(i)-'a']++;
    }
//str="banana"
    for(int i = 0 ; i <str.length();i++){
        int index = str.charAt(i)-'a';  //b=98,a=97==>98-97=1 ,now index = 1
        if(count[index]>0){
            System.out.println(str.charAt(i)+" : "+count[index]);
        }

            count[index] = 0;

    }
    }

    public void removeDuplicateCharacter(String str){
        System.out.println("Original String:"+str);
        for(int i = 0 ; i<str.length();i++){

            boolean duplicate = false;
            for(int j = 0;j<i;j++){
                if(str.charAt(i)==str.charAt(j)){
                   duplicate = true;
                   break;
                }

            }
            if(!duplicate) {
                System.out.print(str.charAt(i));
            }

        }
    }

    public void removeDuplicateCharacterOptimized(String str){
     boolean[] visited = new boolean[256];
     for(int i = 0 ; i < str.length();i++){
         char ch = str.charAt(i);
         if(!visited[ch]){
             System.out.print(ch);
             visited[ch] = true;
         }

     }
    }

    public void firstNonRepeatingCharacter(String str){
    int[] count = new int[256];
    for(int i = 0 ; i <str.length();i++){
       char ch = str.charAt(i);
        count[ch]++;
    }

    for(int i = 0 ;i<str.length();i++){
        char ch =str.charAt(i);
        if(count[ch]==1){
            System.out.println(ch);
            return;

        }
    }
        System.out.println("No non-repeating characters found");
    }

    public static void main(String[] args){
    StringPractice strobj = new StringPractice();
        System.out.println("REVERSE USING TWO POINTER");
    strobj.ReverseStringTwoPointer("computer");
        System.out.println("REVERSE USING STRINGBUILDER");
    strobj.ReverseStringUsingStringBuilder("Data Structures");
        System.out.println("PALINDROME");
        strobj.palindrome("madam");
        System.out.println("COUNT VOWELS AND CONSONANTS");
        strobj.countVowelsandConsonants("Computer Science");
        System.out.println("FREQUENCY OF EACH CHARACTER");
        strobj.FrequencyofEachCharacter("banana");
        System.out.println("FREQUENCY OF EACH CHARACTER WITH SAME ORDER");
        strobj.FrequencyofEachCharacterWithSameOrder("banana");
        System.out.println("REMOVE DUPLICATE CHARACTERS");
        strobj.removeDuplicateCharacter("programming");
        System.out.println();
        System.out.println("REMOVE DUPLICATE CHARACTERS [optimized]");
        strobj.removeDuplicateCharacterOptimized("programming");
        System.out.println();
        System.out.println("FIRST NON REPEATING CHARCTER");
        strobj.firstNonRepeatingCharacter("leetcode");
}
}
