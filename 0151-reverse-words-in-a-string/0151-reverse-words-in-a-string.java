import java.util.StringJoiner;
class Solution {
    public String reverseWords(String s) {
        s = s.trim();
        String strarr[] = s.split("[ ]");
        StringJoiner sj = new StringJoiner(" ");
        for(int i = strarr.length - 1; i >= 0 ; i--){
            if(!strarr[i].isEmpty()){
                sj.add(strarr[i]);
            }

        }
        return sj.toString();


        
    }
}