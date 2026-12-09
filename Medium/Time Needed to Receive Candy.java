class Solution {
    public int candyDistribution(int numAdults, int numChildren) {
        int result = 0;
        int attempt = 0;
        numChildren++;
        while (numChildren > 0) {
            int candiesAssignedToChildren = Math.min(8, numChildren);
            int candiesAssignedToAdult = Math.min(4, numAdults);
            numChildren -= candiesAssignedToChildren;
            numAdults -= candiesAssignedToAdult;
            if (candiesAssignedToAdult < 4) {
                numChildren -= (4 - candiesAssignedToAdult);
            }
            result = attempt * 5;
            attempt++;
        }
        return result;
    }
}
