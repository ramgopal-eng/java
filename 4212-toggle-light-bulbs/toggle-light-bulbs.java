class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer>ll=new ArrayList<>();
        HashMap<Integer, Integer> map = new HashMap<>();
         

         for(int x : bulbs) {
            map.put(x, map.getOrDefault(x, 0) + 1);
        }

            for(int x : map.keySet()) {
              if(map.get(x)%2!=0) {
               ll.add(x);
              }
            }
               Collections.sort(ll);
               return ll;
    }
}