

public class FirstCharacter {

    public static char findFirstCharacter(String str) {


        char[] arr=str.toCharArray();

        boolean[] vistied=new boolean[arr.length];

        for(int i=0;i<arr.length;i++) {

            if(vistied[i]) {
                continue;
            }

            int count=1;

            for(int j=i+1;j<str.length();j++) {
                if(arr[i] == arr[j]) {
                    count++;
                    vistied[j]=true;
                }
            }

            if(count == 1) {
                return arr[i];
            }
        }

       

        return '#';
    }
    
    public static void main(String[] args) {
        String str="swiss";
        System.out.println(findFirstCharacter(str));
    }
}
