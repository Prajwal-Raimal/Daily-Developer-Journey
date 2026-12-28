
public class ReverseString {

    public static String reverseString(String str) {
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<str.length();i++) {
            char ch=str.charAt(i);
            sb.append(ch);
        }

        sb.reverse();
        return sb.toString();
    }


    public static void main(String[] args) {
        
        String str="hello";
        String ans=reverseString(str);
        System.out.println(ans);

    }
}