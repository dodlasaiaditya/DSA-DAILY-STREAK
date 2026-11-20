int maximumWealth(int** accounts, int accountsSize, int* accountsColSize) {
    int largest =0;
    for(int i=0;i<accountsSize;i++){
       int  sum = 0;
        for(int j=0;j<accountsColSize[i];j++){
        sum += accounts[i][j];

        if(sum >largest){
            largest = sum;
        }
         

    }
    }
return largest;
}