# Elevator System Class Diagram

```mermaid
classDiagram
    class Main {
        +main(String[] args)
    }

    class ElevatorController {
        -List~ElevatorCar~ elevators
        +ElevatorController(int elevatorCount, int startFloor)
        +List~ElevatorCar~ getElevators()
        +handleExternalRequest(ExternalRequest request)
        +handleInternalRequest(int elevatorId, InternalRequest request)
        +stepAll()
        -findBestElevator(ExternalRequest request) ElevatorCar
        -score(ElevatorCar car, ExternalRequest request) int
    }

    class ElevatorCar {
        -int id
        -int currentFloor
        -Direction direction
        -ElevatorState state
        -TreeSet~Integer~ upStops
        -TreeSet~Integer~ downStops
        +ElevatorCar(int id, int startFloor)
        +int getId()
        +int getCurrentFloor()
        +Direction getDirection()
        +ElevatorState getState()
        +boolean hasPendingRequests()
        +submitExternalRequest(ExternalRequest request)
        +submitInternalRequest(InternalRequest request)
        +step()
    }

    class Request {
        <<abstract>>
        -int floor
        +Request(int floor)
        +int getFloor()
    }

    class ExternalRequest {
        -Direction direction
        +ExternalRequest(int floor, Direction direction)
        +Direction getDirection()
    }

    class InternalRequest {
        +InternalRequest(int floor)
    }

    class Direction {
        <<enumeration>>
        UP
        DOWN
        IDLE
    }

    class ElevatorState {
        <<enumeration>>
        MOVING
        STOPPED
        IDLE
    }

    Main --> ElevatorController
    ElevatorController "1" o-- "*" ElevatorCar
    ElevatorController --> ExternalRequest
    ElevatorController --> InternalRequest
    Request <|-- ExternalRequest
    Request <|-- InternalRequest
    ElevatorCar --> Direction
    ElevatorCar --> ElevatorState
    ExternalRequest --> Direction
```
