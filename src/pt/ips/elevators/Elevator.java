package pt.ips.elevators;

import java.util.ArrayList;

public class Elevator {
    private int id;
    private int currentFloor;
    private ElevatorState state;
    private ArrayList<Person> passengers;
    private int capacity;
    private int trips;
    private int firstFloor; // andares atendidos, além do térreo
    private int lastFloor;
    private int peopleTransported;

    public Elevator(int id, int firstFloor, int lastFloor) {
        this.id = id;
        this.firstFloor = firstFloor;
        this.lastFloor = lastFloor;
        currentFloor = 0;
        state = ElevatorState.STOPPED;
        passengers = new ArrayList<>();
        capacity = 6;
        trips = 0;
        peopleTransported = 0;
    }

    public int getId() {
        return id;
    }

    public int getTrips() {
        return trips;
    }

    public int getPeopleTransported() {
        return peopleTransported;
    }

    // Regras 2, 3 e 4: todos atendem o térreo e a sua faixa de andares
    public boolean serves(int floor) {
        return floor == 0 || (floor >= firstFloor && floor <= lastFloor);
    }

    public void goUp() {
        currentFloor++;
    }

    public void goDown() {
        currentFloor--;
    }

    public void boardPerson(Person person) {
        passengers.add(person);
    }

    public void disembarkPerson(Person person) {
        passengers.remove(person);
        peopleTransported++;
        // TODO: guardar o tempo de espera da pessoa para calcular a média nas estatísticas
    }

    // Nome do estado em português, para mostrar na tela
    private String getStateName() {
        if (state == ElevatorState.GOING_UP) {
            return "SUBINDO";
        } else if (state == ElevatorState.GOING_DOWN) {
            return "DESCENDO";
        } else if (state == ElevatorState.BOARDING) {
            return "EMBARCANDO";
        } else if (state == ElevatorState.DISEMBARKING) {
            return "DESEMBARCANDO";
        }
        return "PARADO";
    }

    public void showState(int clock) {
        System.out.println("*** Estado do Elevador " + id + " ***");
        System.out.println("Relógio = " + clock);
        System.out.println("Posição: andar " + currentFloor);
        System.out.println("Estado: " + getStateName());
        System.out.println("Passageiros no elevador: " + passengers.size());
        for (Person p : passengers) {
            System.out.println("   P" + p.getId() + " (destino: andar " + p.getDestinationFloor() + ")");
        }
    }

    // Máquina de estados: diz se o elevador pode passar do estado atual para o novo
    private boolean canChangeTo(ElevatorState newState) {
        if (state == ElevatorState.STOPPED) {
            // Acrescentamos PARADO -> EMBARCANDO para quando a pessoa chama o elevador no andar onde ele já está
            return newState == ElevatorState.STOPPED || newState == ElevatorState.GOING_UP
                    || newState == ElevatorState.GOING_DOWN || newState == ElevatorState.BOARDING;
        }
        if (state == ElevatorState.GOING_UP) {
            return newState == ElevatorState.GOING_UP || newState == ElevatorState.DISEMBARKING
                    || newState == ElevatorState.BOARDING || newState == ElevatorState.STOPPED;
        }
        if (state == ElevatorState.GOING_DOWN) {
            return newState == ElevatorState.GOING_DOWN || newState == ElevatorState.DISEMBARKING
                    || newState == ElevatorState.BOARDING || newState == ElevatorState.STOPPED;
        }
        if (state == ElevatorState.DISEMBARKING) {
            return newState == ElevatorState.BOARDING || newState == ElevatorState.GOING_UP
                    || newState == ElevatorState.GOING_DOWN || newState == ElevatorState.STOPPED;
        }
        // estado atual é EMBARCANDO
        return newState == ElevatorState.GOING_UP || newState == ElevatorState.GOING_DOWN
                || newState == ElevatorState.STOPPED;
    }

    // Só entra quem vai no mesmo sentido de quem já está dentro
    private boolean sameDirection(Person person) {
        if (passengers.size() == 0) {
            return true;
        }
        int elevatorDestination = passengers.get(0).getDestinationFloor();
        int personDestination = person.getDestinationFloor();
        if (elevatorDestination > currentFloor && personDestination > currentFloor) {
            return true; // os dois sobem
        }
        if (elevatorDestination < currentFloor && personDestination < currentFloor) {
            return true; // os dois descem
        }
        return false;
    }

    private ArrayList<Person> peopleToBoard(Floor floor) {
        ArrayList<Person> entering = new ArrayList<>();
        int freeSpots = capacity - passengers.size();
        for (Person p : floor.getElevatorQueue(id)) {
            if (entering.size() < freeSpots && sameDirection(p)) {
                entering.add(p);
            }
        }
        return entering;
    }

    // Com passageiros vai para o destino do primeiro; vazio vai para a fila mais próxima
    private int chooseDestination(ArrayList<Floor> floors) {
        if (passengers.size() > 0) {
            return passengers.get(0).getDestinationFloor();
        }
        int destination = currentFloor;
        int shortestDistance = 100; // maior do que qualquer distância possível no prédio
        for (Floor f : floors) {
            if (serves(f.getNumber()) && f.getElevatorQueue(id).size() > 0) {
                int distance = f.getNumber() - currentFloor;
                if (distance < 0) {
                    distance = -distance;
                }
                if (distance < shortestDistance) {
                    shortestDistance = distance;
                    destination = f.getNumber();
                }
            }
        }
        return destination;
    }

    // Cada passo é uma mudança de estado e vale 1 unidade de tempo
    public void step(ArrayList<Floor> floors) {
        Floor floor = floors.get(currentFloor);

        // Regra 7: primeiro desembarca quem chegou ao destino
        ArrayList<Person> leaving = new ArrayList<>();
        for (Person p : passengers) {
            if (p.getDestinationFloor() == currentFloor) {
                leaving.add(p);
            }
        }
        if (leaving.size() > 0 && canChangeTo(ElevatorState.DISEMBARKING)) {
            state = ElevatorState.DISEMBARKING;
            for (Person p : leaving) {
                disembarkPerson(p);
            }
            return;
        }

        // Depois embarca quem está na fila deste elevador (no máximo 6 lá dentro)
        ArrayList<Person> entering = peopleToBoard(floor);
        if (entering.size() > 0 && canChangeTo(ElevatorState.BOARDING)) {
            state = ElevatorState.BOARDING;
            for (Person p : entering) {
                floor.removePerson(p);
                boardPerson(p);
            }
            return;
        }

        // Senão, anda um andar na direção do destino
        int destination = chooseDestination(floors);
        if (destination > currentFloor && canChangeTo(ElevatorState.GOING_UP)) {
            if (state != ElevatorState.GOING_UP) {
                trips++; // o elevador começou a andar: conta uma viagem
            }
            state = ElevatorState.GOING_UP;
            goUp();
        } else if (destination < currentFloor && canChangeTo(ElevatorState.GOING_DOWN)) {
            if (state != ElevatorState.GOING_DOWN) {
                trips++; // o elevador começou a andar: conta uma viagem
            }
            state = ElevatorState.GOING_DOWN;
            goDown();
        } else {
            // nada para fazer, ou precisa parar antes de inverter o sentido
            state = ElevatorState.STOPPED;
        }
    }
}
