class Solution {
    public int reverseDegree(String s) 
    {
        int degree=0;
        for(int i=1;i<=s.length();i++)
        {
            int ch='z'-s.charAt(i-1)+1;
            degree+=i*ch;  
        }
        return degree;
    }
}