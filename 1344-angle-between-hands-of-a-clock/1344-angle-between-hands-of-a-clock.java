class Solution {
    public double angleClock(int hour, int minutes) {
        double m=minutes;
        double min=m/5;
        min=min*30;
        if(hour==12)hour=0;
        double hr=((hour)*30)+(m/60)*30;
        return Math.min(360-Math.abs(min-hr),Math.abs(min-hr));
    }
}