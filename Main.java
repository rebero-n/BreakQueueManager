public class Main {

    public static void main(String[] args) {

        BreakController controller = new BreakController();

        Agent agent1 = new Agent("Alice");
        Agent agent2 = new Agent("Bob");

        controller.requestBreak(agent1);
        controller.requestBreak(agent2);

        controller.startNextBreak();
        controller.startNextBreak();
        controller.startNextBreak(); // tests empty queue
    }
}
