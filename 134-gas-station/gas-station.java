class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {

        int totalGas=0;
        int totalCost =0;

        for(int G :gas){
            totalGas+=G;
        }

        for(int C:cost){
            totalCost += C;
        }

        if(totalCost>totalGas)return -1;

        int totalFuel =0;
        int starting_index=0;

        for(int i =0;i<cost.length;i++){
            totalFuel+= gas[i]-cost[i];

            if(totalFuel<0){
                starting_index =i+1;
                totalFuel=0;
            }
        }

        return starting_index;
    }
}