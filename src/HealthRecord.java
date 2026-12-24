// Anuwat Tanjai 680610801

public class HealthRecord {
    private int height;
    private boolean hasHeight = false;                          // Flag that is HealthRecord already has height record
    private static final int MIN_PERMITTED_HEIGHT = 30;
    private static final int MAX_PERMITTED_HEIGHT = 275;
    private static final int DEFAULT_HEIGHT = 165;              // average Thai heigh
    private static int tallestHeight = MIN_PERMITTED_HEIGHT;
    private static int shortestHeight = MAX_PERMITTED_HEIGHT;
    private static int counter = 0;                             // count number of objects
    private static double averageHeight = 0.0;                  // track average height

    public HealthRecord(int height) {
        this.setHeight(height);
        counter++;
    }
    public int getHeight() {
        return height;
    }
    public void setHeight(int height) {
        int validatedHeight = (height >= MIN_PERMITTED_HEIGHT && height <= MAX_PERMITTED_HEIGHT)    // Check validation of the height
                ? height            // if condition
                : DEFAULT_HEIGHT;   // else condition
        if (!hasHeight){
            averageHeight = (averageHeight * counter + validatedHeight) / (counter + 1.0);
            hasHeight = true;
        }
        else if (counter > 0) {
            averageHeight = (averageHeight * counter - this.height + validatedHeight) / counter;
        }

        this.height = validatedHeight;

        if (this.height > tallestHeight){
            tallestHeight = this.height;
        }
        if (this.height < shortestHeight) {
            shortestHeight = this.height;
        }
    }
    public static int getTallestHeight(){
        return tallestHeight;
    }
    public static int getShortestHeight() {
        return shortestHeight;
    }
    public String getDetails() {
        return "Height (cm): " + getHeight();
    }
    public static String getClassDetails() {
        return "The tallest height (cm): " + getTallestHeight() + "\n" +
                "The shortest height (cm): " + getShortestHeight() + "\n" +
                "The average height (cm): " + getAverageHeight();
    }
    public static double getAverageHeight(){
        return averageHeight;
    }
}
