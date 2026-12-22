public class Majority {
    
    public static int majorityElement(int[] arr) {
        int half=arr.length/2;

        for(int i=0;i<arr.length;i++) {
            int count=1;
            for(int j=i+1;j<arr.length;j++) {
                if(arr[i] == arr[j]) {
                    count++;
                }
            }
            if(count > half) {
                return arr[i];
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] arr={2,2,1,3};
        System.out.println(majorityElement(arr));
        
    }

}
