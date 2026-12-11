public class Player {

    private int servedCount;

    public Player() {
        servedCount = 0;
    }

    public void addServedCount() {
        servedCount++;
    }

    public int getServedCount() {
        return servedCount;
    }

    public void reset() {
        servedCount = 0;
    }
}