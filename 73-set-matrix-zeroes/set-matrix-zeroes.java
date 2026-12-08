class Solution {
    public void setZeroes(int[][] matrix) {
    int m =matrix.length;
    int n = matrix[0].length;
    int copy[][] = new int[m][n];
for(int i=0;i<m;i++){
    for(int j=0;j<n;j++){
copy[i][j]=matrix[i][j];
    }
}
for(int i=0;i<m;i++){
    for(int j=0;j<n;j++){
        if(copy[i][j]==0){
            for(int col=0;col<n;col++){
                matrix[i][col]=0;
            }
            for(int row=0;row<m;row++){
                matrix[row][j]=0;
            }
        }
    }
}

    }
}



        
    
