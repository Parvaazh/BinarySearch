class Solution {
    public boolean lemonadeChange(int[] bills) {
        int fives=0;int tens=0;int twenties=0;
        for(int i=0;i<bills.length;i++){
            if(bills[i]==5){
                fives+=1;
            }
            if(bills[i]==10&&fives>=1){
                fives-=1;
                tens+=1;
            }else if(bills[i]==10&&fives<1){
                return false;
            }
            if(bills[i]==20&&tens>=1&&fives>=1){
                tens-=1;
                fives-=1;
                twenties+=1;
            }else if(bills[i]==20&&fives>=3&&tens==0){
                fives-=3;
            }
            else if(bills[i]==20){
                return false;
            }
        }
        return true;
    }
}