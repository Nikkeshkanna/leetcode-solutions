import java.util.*;
class Solution {
    public int scoreOfString(String s) 
    {
        int sum=0;
        for(int i=1;i<s.length();i++)
        {
            int first=s.charAt(i);
            int second=s.charAt(i-1);
            sum+=Math.abs(second-first);
        }
        return sum;
        
    }
}