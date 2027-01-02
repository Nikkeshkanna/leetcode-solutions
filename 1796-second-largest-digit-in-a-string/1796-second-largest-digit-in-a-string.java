class Solution {
    public int secondHighest(String s) 
    {
        Set<Integer> con = new HashSet<>();
        for(int i=0;i<s.length();i++)
        {
            char c = s.charAt(i);
            if (c >= '0' && c <= '9')
            {
                int num = c - '0';
                con.add(num);
            }
        }
        int max1=-1;
        int max2=-1;
        for(int val:con)
        {
            if(val>max1)
            {
                max2=max1;
                max1=val;
            }
        }
        return max2;
    }
}