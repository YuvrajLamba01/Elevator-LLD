import java.util.TreeSet;

public class ElevatorCar {
    private final int id;
    private int currentFloor;
    private Direction direction;
    private ElevatorState state;
    private final TreeSet<Integer> upStops;
    private final TreeSet<Integer> downStops;

    public ElevatorCar(int id, int startFloor) {
        this.id = id;
        this.currentFloor = startFloor;
        this.direction = Direction.IDLE;
        this.state = ElevatorState.IDLE;
        this.upStops = new TreeSet<>();
        this.downStops = new TreeSet<>();
    }

    public int getId() {
        return id;
    }

    public int getCurrentFloor() {
        return currentFloor;
    }

    public Direction getDirection() {
        return direction;
    }

    public ElevatorState getState() {
        return state;
    }

    public boolean hasPendingRequests() {
        return !upStops.isEmpty() || !downStops.isEmpty();
    }

    public void submitExternalRequest(ExternalRequest request) {
        addStop(request.getFloor());
    }

    public void submitInternalRequest(InternalRequest request) {
        addStop(request.getFloor());
    }

    private void addStop(int targetFloor) {
        if (targetFloor == currentFloor) {
            state = ElevatorState.STOPPED;
            return;
        }

        if (targetFloor > currentFloor) {
            upStops.add(targetFloor);
        } else {
            downStops.add(targetFloor);
        }

        if (state == ElevatorState.IDLE) {
            direction = targetFloor > currentFloor ? Direction.UP : Direction.DOWN;
            state = ElevatorState.MOVING;
        }
    }

    public void step() {
        if (!hasPendingRequests()) {
            state = ElevatorState.IDLE;
            direction = Direction.IDLE;
            return;
        }

        if (direction == Direction.UP || direction == Direction.IDLE) {
            Integer nextUp = upStops.ceiling(currentFloor + 1);
            if (nextUp != null) {
                moveOneFloor(Direction.UP);
                if (currentFloor == nextUp) {
                    upStops.remove(nextUp);
                    state = ElevatorState.STOPPED;
                }
                if (!upStops.isEmpty()) {
                    direction = Direction.UP;
                } else if (!downStops.isEmpty()) {
                    direction = Direction.DOWN;
                } else {
                    direction = Direction.IDLE;
                }
                return;
            }
            direction = Direction.DOWN;
        }

        Integer nextDown = downStops.floor(currentFloor - 1);
        if (nextDown != null) {
            moveOneFloor(Direction.DOWN);
            if (currentFloor == nextDown) {
                downStops.remove(nextDown);
                state = ElevatorState.STOPPED;
            }
            if (!downStops.isEmpty()) {
                direction = Direction.DOWN;
            } else if (!upStops.isEmpty()) {
                direction = Direction.UP;
            } else {
                direction = Direction.IDLE;
            }
            return;
        }

        if (!upStops.isEmpty()) {
            direction = Direction.UP;
            state = ElevatorState.MOVING;
        } else {
            direction = Direction.IDLE;
            state = ElevatorState.IDLE;
        }
    }

    private void moveOneFloor(Direction moveDirection) {
        if (moveDirection == Direction.UP) {
            currentFloor++;
        } else if (moveDirection == Direction.DOWN) {
            currentFloor--;
        }
        state = ElevatorState.MOVING;
    }

    @Override
    public String toString() {
        return "ElevatorCar{" +
                "id=" + id +
                ", currentFloor=" + currentFloor +
                ", direction=" + direction +
                ", state=" + state +
                ", upStops=" + upStops +
                ", downStops=" + downStops +
                '}';
    }
}
