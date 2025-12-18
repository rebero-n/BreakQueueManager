import java.util.LinkedList;
import java.util.Queue;

public class BreakController {

    private final Queue<Agent> breakQueue;

    public BreakController() {
        breakQueue = new LinkedList<>();
    }

    public void requestBreak(Agent agent) {
        breakQueue.add(agent);
        System.out.println(agent.getName() + " requested a break.");
    }

    public void startNextBreak() {
        if (!breakQueue.isEmpty()) {
            Agent agent = breakQueue.poll();
            agent.setOnBreak(true);
            System.out.println(agent.getName() + " is now on break.");
        } else {
            System.out.println("No agents waiting for a break.");
        }
    }
}
