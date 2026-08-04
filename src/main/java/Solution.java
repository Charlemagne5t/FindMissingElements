import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        List<Integer> res = new ArrayList<>();
        boolean[] pres = new boolean[102];
        int s = 105;
        int e = 0;
        for(int x : nums){
            s = Math.min(s, x);
            e = Math.max(e, x);
            pres[x] =true;
        }
        for(int i = s + 1; i< e; i++){
            if(!pres[i]){
                res.add(i);
            }
        }
        
        return res;
    }
}