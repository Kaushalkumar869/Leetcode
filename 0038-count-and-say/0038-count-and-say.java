class Solution {
    public String countAndSay(int n) {
        if(n==1){
            return "1";
        }
        String s = "1";
        for(int i=1;i<n;i++){
            int count = 1;
            String ans = "";
            for(int j=1;j<s.length();j++){
                if(s.charAt(j)==s.charAt(j-1)){
                    count++;
                }
                else{
                    ans = ans+count+s.charAt(j-1);
                    count = 1;
                }
            }
            ans = ans + count + s.charAt(s.length()-1);
            s = ans;
        }
        return s;
    }
}