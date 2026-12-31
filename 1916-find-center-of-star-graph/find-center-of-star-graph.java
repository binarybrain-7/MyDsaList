class Solution {
    public int findCenter(int[][] edges) {
        int n = edges.length;
        int a=edges[0][0];
        int b = edges[0][1];

        for(int i=1;i<n;i++){
if(a!=edges[i][0] && a!=edges[i][1]){
    return b;
}else if(b!=edges[i][0] && b!=edges[i][1]){
    return a;
}
        }
        return -1;
    }
}