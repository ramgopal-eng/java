class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        ArrayList<Integer>ll=new ArrayList<>();
        List<List<Integer>>ans=new ArrayList<>();
        Arrays.sort(candidates);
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
            if(i>idx && candidates[i]==candidates[i-1]){
                continue;
            }
            ll.add(candidates[i]);
            sub(candidates,target-candidates[i],i+1,ll,ans);
            ll.remove(ll.size()-1);
            
         }
    }
}