package STRINGS;

public class COMPRESSION {
    public static void main(String[] args) {
        String str = "aaabbbbcccde";
        String ans = "" + str.charAt(0);
        int count = 1;
        for (int i =1;i<str.length();i++){
            char curr = str.charAt(i);
            char prev = str.charAt(i-1);
            if(curr == prev){
                count++;
            }
            else {
               if(count > 1) ans += count;// count total 'a'
                count = 1; // to make count starting for 'b'
                ans += curr;
            }
        }
        if(count > 1)
        ans += count;
        System.out.println(ans);
    }
}
