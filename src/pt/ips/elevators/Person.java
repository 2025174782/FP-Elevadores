package pt.ips.elevators;

public class Person {
    private int id;
    private int originFloor;
    private int destinationFloor;
    private int waitingTime;
    private int elevator; // fila (elevador) onde a pessoa espera; ela não troca de fila

    public Person(int id, int originFloor, int destinationFloor, int elevator) {
        this.id = id;
        this.originFloor = originFloor;
        this.destinationFloor = destinationFloor;
        this.elevator = elevator;
        waitingTime = 0;
    }

    public int getId() {
        return id;
    }

    public int getOriginFloor() {
        return originFloor;
    }

    public int getDestinationFloor() {
        return destinationFloor;
    }

    public int getWaitingTime() {
        return waitingTime;
    }

    public int getElevator() {
        return elevator;
    }

    // Regra 6: o tempo de espera aumenta a cada ciclo
    public void increaseWaitingTime() {
        waitingTime++;
    }
}
