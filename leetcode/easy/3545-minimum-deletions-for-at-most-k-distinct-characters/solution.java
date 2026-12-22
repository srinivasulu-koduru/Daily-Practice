class Solution {
    public int minDeletion(String s, int k) {
        Integer[] freq=new Integer[26];
        Arrays.fill(freq, 0);
        for(int ch:s.toCharArray())
        {
             freq[ch-'a']++;
        }
        Arrays.sort(freq, Collections.reverseOrder());
        int count=0;
        for(int num:freq)
        {
            if(num!=0)
                count++;
        }
        int k1=count-k;
        if(k1<=0) return 0;
        int r=0;
        int j=25;
        for(int i=0;i<=25;i++)
        {
            System.out.print(freq[i]+" ");
        }
        System.out.println(k1);
        while(k1!=0)
        {
            if(j>=0&&freq[j]!=0)
            {
                r+=freq[j];
                  k1--;
            }
            j--;
        }
        return r;
    }
}