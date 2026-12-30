class Solution {
    public String kthDistinct(String[] arr, int k) {
        int n=arr.length;
        HashMap<String,Integer>map=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            String s=arr[i];
            if(map.containsKey(s)){
                int frq=map.get(s);
                map.put(s,frq+1);
            }
            else{
                map.put(s,1);
            }
        }
        int count=0;
        for(int i = 0; i < arr.length; i++) {
            if(map.get(arr[i]) == 1) {
                count++;
                if(count == k) {
                    return arr[i];
                }
            }
        }

            return "";
           
    }
}