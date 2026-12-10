class Solution {
    public int candyDistribution(int numAdults, int numChildren) {
        
    int time = 0;

        while(true) {

            int adultGive = Math.min(numAdults, 4);
            int childGive = Math.min(numChildren + 1, 8);

            if(numAdults < 4) {
                childGive = Math.min(numChildren + 1, 8 + 4 - numAdults);
            }

            if(numChildren + 1 < 8) {
                adultGive = Math.min(numAdults, 4 + 8 - (numChildren + 1));
            }

            if(childGive > numChildren) {
                return time;
            }

            numAdults -= adultGive;
            numChildren -= childGive;

            time += 5;
    }
    }
}