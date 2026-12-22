class Solution {
    public int minDeletion(String s, int k) {
        Map<Character,Integer> map = new HashMap<>();

        for(char ch : s.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }

        List<Integer> freqs = new ArrayList<>(map.values());
        Collections.sort(freqs);

        int distCharLen = freqs.size();

        int rem = distCharLen - k;

        if(rem <= 0){
            return 0;
        }

        int ans = 0;
        for(int i=0;i<rem;i++){
            ans += freqs.get(i);
        }

        return ans;
    }
}