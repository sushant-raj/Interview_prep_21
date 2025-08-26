package array;
import java.util.*;

public class DupliUsingMap{
    public static void main(String[] args){
        int arr[] = {3,5,7,4,4,6,3};
        
        HashMap<Integer, Integer> hm = new HashMap<Integer, Integer>();
        for(int num : arr){
            Integer count = hm.get(num);
            if(count == null){
                hm.put(num, 1);
            }
            else{
                count++;
                hm.put(num,count);
            }
        }
        for(Map.Entry<Integer, Integer> ma: hm.entrySet()){
            if(ma.getValue()>1){
                System.out.println(ma.getKey());
            }
        }
    }
    
}
