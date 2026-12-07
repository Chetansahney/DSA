class Solution {
    public boolean canPlaceFlowers(int[] flowerbed, int n) {
        int size=flowerbed.length;
        int i=0,count=0;

        while(i<size)
        {
            if(flowerbed[i]==0)
            {
                if(i-1>=0&&flowerbed[i-1]==1)
                {
                    i++;
                }
                else if(i+1<size&&flowerbed[i+1]==1)
                {
                    i++;
                }
                else
                { flowerbed[i]=1;
                    count++;i++;
                }
            }
            else
            i++;
        }
        return count>=n;
    }
}