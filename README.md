# Elevator System (Java)

This project contains:
- A low-level object-oriented design for a multi-elevator system.
- A runnable Java implementation with request assignment and step-by-step simulation.

## Class Diagram

See [CLASS_DIAGRAM.md](CLASS_DIAGRAM.md).

## Design Notes

- `ElevatorController` is the dispatcher and owns all elevators.
- `ElevatorCar` keeps two ordered stop queues (`upStops`, `downStops`) for directional movement.
- `ExternalRequest` is a hall call with floor + direction.
- `InternalRequest` is a cabin destination selection.
- Assignment strategy prefers nearest elevator that is idle or already moving in a compatible direction.

## How to Run

From the project root:

```powershell
javac src\*.java
java -cp src Main
```
