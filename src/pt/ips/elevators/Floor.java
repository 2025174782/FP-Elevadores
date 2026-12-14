package pt.ips.elevators;

import java.util.ArrayList;

public class Floor {
    private int number;
    private ArrayList<Person> queue;

    public Floor(int number) {
        this.number = number;
        queue = new ArrayList<>();
    }

    public int getNumber() {
        return number;
    }

    public void addPerson(Person person) {
        queue.add(person);
    }

    public void removePerson(Person person) {
        queue.remove(person);
    }

    // Pessoas deste andar que esperam por um elevador específico
    public ArrayList<Person> getElevatorQueue(int elevatorId) {
        ArrayList<Person> result = new ArrayList<>();
        for (Person p : queue) {
            if (p.getElevator() == elevatorId) {
                result.add(p);
            }
        }
        return result;
    }

    public int getTotalPeople() {
        return queue.size();
    }

    public void updateWaitingTimes() {
        for (Person p : queue) {
            p.increaseWaitingTime();
        }
    }
}
