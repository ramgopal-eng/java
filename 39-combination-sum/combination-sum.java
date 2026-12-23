class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        ArrayList<Integer>ll=new ArrayList<>();
        List<List<Integer>>ans=new ArrayList<>();
         sub(candidates,target,0,ll,ans);
         return ans;
    }
    static void sub(int[] candidates,int target,int idx, ArrayList<Integer>ll, List<List<Integer>>ans){
        
        if(target==0){
            ans.add(new ArrayList<>(ll));
            return;
        }
        if(target<0){
            return;
        }
         for(int i=idx;i<candidates.length;i++){
            ll.add(candidates[i]);
            sub(candidates,target-candidates[i],i,ll,ans);
            ll.remove(ll.size()-1);
         }
    }
}