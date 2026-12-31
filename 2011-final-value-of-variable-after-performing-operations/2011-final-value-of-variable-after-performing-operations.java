class Solution {
    public int finalValueAfterOperations(String[] operations) 
    {
        int X=0;
        int val=0;
        for( String word:operations)
        {
            if(word.equals("++X"))
            {
                val=1;
            }else if(word.equals("X++")){
                val=1;
            }else{
                val=-1;
            } 
            System.out.println(X+" + "+ val +" == "+(val+X)+" ==>"+ word);
            X+=val;
            }
        return X;
    }
}