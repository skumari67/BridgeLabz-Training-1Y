import java.util.*;
public class Anagrams {
    public static void main(String[] args) {
        String str1 = "elbow";
        String str2= "below";
        char[] arr1 = str1.toCharArray();
        char[] arr2 = str2.toCharArray();
        Arrays.sort(arr1);
        Arrays.sort(arr2);
        if (Arrays.equals(arr1,arr2)){
            System.out.println("Anagram");
        }else{
            System.out.println("not Anagram");
        }

    }
}