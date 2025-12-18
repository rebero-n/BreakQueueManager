public class Agent {

    private final String name;
    private boolean onBreak;

    public Agent(String name) {
        this.name = name;
        this.onBreak = false;
    }

    public String getName() {
        return name;
    }

    public boolean isOnBreak() {
        return onBreak;
    }

    public void setOnBreak(boolean onBreak) {
        this.onBreak = onBreak;
    }
}
