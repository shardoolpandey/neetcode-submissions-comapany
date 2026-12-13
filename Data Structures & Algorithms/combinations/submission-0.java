class Solution {
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> ds=new ArrayList<>();
        f(ans,ds,1,n,k);
        return ans;
    }
    public void f(List<List<Integer>> ans,List<Integer> ds,int i,int n,int k)
    {
        if(i>n)
        {
            if(ds.size()==k)
            {
                ans.add(new ArrayList<>(ds));
            }
            return;
        }
        ds.add(i);
        f(ans,ds,i+1,n,k);
        ds.remove(ds.size()-1);
        f(ans,ds,i+1,n,k);

    }
}