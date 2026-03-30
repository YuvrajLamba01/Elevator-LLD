import java.util.ArrayList;
import java.util.List;

public class ElevatorController {
    private final List<ElevatorCar> elevators;

    public ElevatorController(int elevatorCount, int startFloor) {
        this.elevators = new ArrayList<>();
        for (int i = 1; i <= elevatorCount; i++) {
            elevators.add(new ElevatorCar(i, startFloor));
        }
    }

    public List<ElevatorCar> getElevators() {
        return elevators;
    }

    public void handleExternalRequest(ExternalRequest request) {
        ElevatorCar bestElevator = findBestElevator(request);
        bestElevator.submitExternalRequest(request);
    }

    public void handleInternalRequest(int elevatorId, InternalRequest request) {
        if (elevatorId <= 0 || elevatorId > elevators.size()) {
            throw new IllegalArgumentException("Invalid elevator id: " + elevatorId);
        }
        elevators.get(elevatorId - 1).submitInternalRequest(request);
    }

    public void stepAll() {
        for (ElevatorCar elevator : elevators) {
            elevator.step();
        }
    }

    private ElevatorCar findBestElevator(ExternalRequest request) {
        ElevatorCar best = elevators.get(0);
        int bestScore = score(best, request);

        for (int i = 1; i < elevators.size(); i++) {
            ElevatorCar candidate = elevators.get(i);
            int candidateScore = score(candidate, request);
            if (candidateScore < bestScore) {
                best = candidate;
                bestScore = candidateScore;
            }
        }
        return best;
    }

    private int score(ElevatorCar car, ExternalRequest request) {
        int distance = Math.abs(car.getCurrentFloor() - request.getFloor());

        if (car.getDirection() == Direction.IDLE) {
            return distance;
        }

        boolean sameDirection = car.getDirection() == request.getDirection();
        boolean onTheWay =
                (car.getDirection() == Direction.UP && request.getFloor() >= car.getCurrentFloor()) ||
                (car.getDirection() == Direction.DOWN && request.getFloor() <= car.getCurrentFloor());

        if (sameDirection && onTheWay) {
            return distance;
        }

        return distance + 100;
    }
}
