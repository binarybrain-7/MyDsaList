class Solution {
    public int distributeCandies(int[] candyType) {
        int n = candyType.length;
        int m = n/2;
        int cnt=0;
        Set<Integer>  set = new HashSet<>();
        for(int i=0;i<n;i++){
            if(!set.contains(candyType[i])){
cnt++;
set.add(candyType[i]);
            }
        }
        return Math.min(m,cnt);
    }
}