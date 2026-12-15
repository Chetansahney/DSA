class Solution {
    int dirx[] = {0, 0, 1, -1};
    int diry[] = {-1, 1, 0, 0};
    int r2,c2;int n,m;
    public void dfs(int [][]land,int i,int j)
    {
        land[i][j]=0;

        r2=Math.max(r2,i);
        c2=Math.max(c2,j);

        for(int k=0;k<4;k++)
        {
            int newrow=i+dirx[k];
            int newcol=j+diry[k];
            if(newrow>=0 && newrow<n &&newcol>=0 &&newcol<m && land[newrow][newcol]==1)
            {
                dfs(land,newrow,newcol);
            }
        }
    }
    public int[][] findFarmland(int[][] land) {
         n=land.length;
         m=land[0].length;
         List<int[]> list = new ArrayList<>();

        for(int i=0;i<n;i++)
        {
            for(int j=0;j<m;j++)
            {
                if(land[i][j]==1)
                {
                    int r1=i;
                    int c1=j;
                    r2=-1;c2=-1;
                    dfs(land,i,j);
                    list.add(new int[]{r1, c1, r2, c2});
                }
            }
        }

        return list.toArray(new int[list.size()][]);
        
    }
}