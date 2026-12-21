class Solution {
    public int computeArea(int ax1, int ay1, int ax2, int ay2,
                           int bx1, int by1, int bx2, int by2) {
        long areaA = (long) (ax2 - ax1) * (ay2 - ay1);
        long areaB = (long) (bx2 - bx1) * (by2 - by1);

        long overlapWidth = Math.max(0L, (long) Math.min(ax2, bx2) - Math.max(ax1, bx1));
        long overlapHeight = Math.max(0L, (long) Math.min(ay2, by2) - Math.max(ay1, by1));
        long overlapArea = overlapWidth * overlapHeight;

        return (int) (areaA + areaB - overlapArea);
    }
}