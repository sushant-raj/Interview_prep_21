package array;

/*import java.util.HashSet;

public class DuplicateArray{
    public static void main(String[] args){
        int[] a = {3,45,6,32,56,3};
        
        HashSet<Integer> hs = new HashSet<Integer>();
        for(int i =0; i<a.length; i++){
            if(!hs.add(a[i])){
                System.out.println(a[i]);
            }
        }   
    }
} */


import java.util.HashSet;
public class DuplicateArray{
    public static void main(String[] args){
        int arr[] = {1,5,6,5,1,66,7,77,66};
        
        HashSet set = new HashSet();
        for(int i = 0; i<arr.length; i++){
            if(!set.add(arr[i])){
                System.out.println(arr[i]);
            }
        }
    }
}