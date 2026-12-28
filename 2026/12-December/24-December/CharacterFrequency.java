

public class CharacterFrequency {
    public static void countFrequency(String str) {

        boolean[] visited=new boolean[str.length()];

        int n=str.length();
        for(int i=0;i<n;i++) {
            if(visited[i]) {
                continue;
            }

            int count=1;
            for(int j=i+1;j<n;j++) {
                if(str.charAt(i) == str.charAt(j)) {
                    count++;
                    visited[j]=true;
                }
            }

            System.out.println(str.charAt(i) + " = " + count);
        }
    }

    public static void main(String[] args) {
        String str="programming";
        countFrequency(str);
    }
}
