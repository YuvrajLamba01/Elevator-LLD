public class Main {
    public static void main(String[] args) {
        ElevatorController controller = new ElevatorController(3, 0);

        controller.handleExternalRequest(new ExternalRequest(4, Direction.UP));
        controller.handleExternalRequest(new ExternalRequest(8, Direction.DOWN));
        controller.handleExternalRequest(new ExternalRequest(2, Direction.UP));

        controller.handleInternalRequest(1, new InternalRequest(10));
        controller.handleInternalRequest(2, new InternalRequest(1));

        for (int tick = 1; tick <= 12; tick++) {
            System.out.println("Tick " + tick);
            controller.stepAll();
            for (ElevatorCar car : controller.getElevators()) {
                System.out.println(car);
            }
            System.out.println();
        }
    }
}
