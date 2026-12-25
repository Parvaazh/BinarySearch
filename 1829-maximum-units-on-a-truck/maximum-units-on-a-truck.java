class Solution {
    public int maximumUnits(int[][] boxTypes, int truckSize) {
        Arrays.sort(boxTypes, (a, b) -> Integer.compare(b[1], a[1]));
        int totalUnits=0;
        for(int box[]:boxTypes){
            int count=Math.min(box[0],truckSize);
            truckSize-=count;
            totalUnits+=box[1]*count;
            if(truckSize==0){
                break;
            }
        }
        return totalUnits;
    }
}