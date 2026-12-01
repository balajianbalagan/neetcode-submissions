class Solution {
    public boolean helper(String s, int i,int j){
        int r = j;
        int l = i;
        while(l<r){
            if(s.charAt(l) != s.charAt(r)){
                return false;
            }
            l++;
            r--;
        }
        return true;
    }
    public boolean validPalindrome(String s) {
        int moves=0;
        int n = s.length();
        int l=0;
        int r=n-1;
        while(l<r){
            if(s.charAt(l)!=s.charAt(r)){
                if(s.charAt(l+1) == s.charAt(r) || s.charAt(l) == s.charAt(r-1)){
                    return helper(s,l,r-1) || helper(s,l+1,r);
                }else{
                    return false;
                }
            }else{
                l++;
                r--;
            }
        }
        return true;

    }
}