public class StepTracker{
    private int minActiveSteps;
    private int daysTracked;
    private int totalSteps;
    private int activeDaysCount;
    
    public StepTracker(int min){
        minActiveSteps = min;
        daysTracked = 0;
        totalSteps = 0;
        activeDaysCount = 0;
    }
    public int activeDays(){
        return activeDaysCount;
    }
    public double averageSteps(){
        if (daysTracked == 0) {
            return 0.0;
        }
        return ((double)(totalSteps))/((double)(daysTracked));
    }
    public void addDailySteps(int num){
        daysTracked++;
        totalSteps = totalSteps + num;
        if (num >= minActiveSteps){
            activeDaysCount++;
        }
    }
}