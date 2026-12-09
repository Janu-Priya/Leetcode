class Solution {
    public boolean isAnagram(String s, String t) {
        int a=s.length();
        int b=t.length();
        char[] S=s.toCharArray();
        char[] T=t.toCharArray();
        Arrays.sort(S);
        Arrays.sort(T);
        String S1=new String(S);
        String S2=new String(T);
        if(a!=b){
            return false;
        }
        else if(S1.equals(S2)){
            return true;
        }   
        else{
            return false;
        }
     }
}