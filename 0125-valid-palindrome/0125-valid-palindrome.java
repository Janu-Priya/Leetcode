class Solution {
    public boolean isPalindrome(String s) {
        String S=s.replaceAll("[^a-zA-Z0-9]","").toLowerCase();
        char t[]=S.toCharArray();
        int i=0;
        int j=t.length-1;
        while(i<j){
            char temp=t[i];
            t[i]=t[j];
            t[j]=temp;
        i++;
        j--;
        }
        String J=new String(t);
    if(J.equals(S)){
        return  true;
    }
    
        return false;
    
    }
}