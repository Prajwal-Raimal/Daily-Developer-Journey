import java.util.ArrayList;
import java.util.List;

public class Leaders {

    public static List<Integer> leaders(int[] arr) {
        List<Integer> list=new ArrayList<>();


        for(int i=0;i<arr.length;i++) {
            int leader=arr[i];
            boolean isValid=true;
            for(int j=i+1;j<arr.length;j++) {
                if(arr[j] > arr[i]) {
                    isValid=false;
                    break;
                } 
            }
            if(isValid) {
                list.add(leader);
            }
        }
        return list;
    }
    
    public static void main(String[] args) {
     int[] arr={16,17,4,3,5,2};  
      System.out.println(leaders(arr)); 
    }

}
