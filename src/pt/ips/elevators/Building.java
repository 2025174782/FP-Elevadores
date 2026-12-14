package pt.ips.elevators;

import java.util.ArrayList;
import java.util.Scanner;

public class Building {
    private ArrayList<Floor> floors;
    private ArrayList<Elevator> elevators;
    private int clock;
    private int nextPersonId;
    private Scanner keyboard;

    public Building() {
        floors = new ArrayList<>();
        elevators = new ArrayList<>();
        clock = 0;
        nextPersonId = 1;
        keyboard = new Scanner(System.in);

        for (int i = 0; i <= 10; i++) {
            floors.add(new Floor(i));
        }
        elevators.add(new Elevator(1, 1, 5));  // térreo e andares 1 a 5
        elevators.add(new Elevator(2, 6, 10)); // térreo e andares 6 a 10
        elevators.add(new Elevator(3, 1, 10)); // todos os andares
    }

    private ArrayList<Elevator> possibleElevators(int origin, int destination) {
        ArrayList<Elevator> possible = new ArrayList<>();
        for (Elevator e : elevators) {
            if (e.serves(origin) && e.serves(destination)) {
                possible.add(e);
            }
        }
        return possible;
    }

    private void addPersonToQueue(int origin, int destination, int elevatorId) {
        Person p = new Person(nextPersonId, origin, destination, elevatorId);
        nextPersonId++;
        floors.get(origin).addPerson(p);
        System.out.println("Pessoa P" + p.getId() + " na fila do elevador " + elevatorId + " no andar " + origin);
    }

    public void showState() {
        for (Elevator e : elevators) {
            e.showState(clock);
            System.out.println();
        }
    }

    public void showQueues() {
        for (Elevator e : elevators) {
            System.out.println("*** FILAS DE ESPERA NOS ANDARES DO ELEVADOR " + e.getId() + " ***");
            System.out.println("Relógio = " + clock);
            for (Floor f : floors) {
                if (e.serves(f.getNumber())) {
                    ArrayList<Person> queue = f.getElevatorQueue(e.getId());
                    System.out.print("Andar " + f.getNumber() + ": " + queue.size() + " pessoas");
                    for (Person p : queue) {
                        System.out.print(" P" + p.getId());
                    }
                    System.out.println();
                }
            }
            System.out.println();
        }
    }

    // Opção 5: estatísticas
    public void showStatistics() {
        System.out.println("*** ESTATÍSTICAS ***");
        int total = 0;
        for (Elevator e : elevators) {
            total += e.getPeopleTransported();
        }
        System.out.println("Total de pessoas transportadas: " + total);
        // TODO: pessoas atualmente em espera (somar as filas de todos os andares)
        // TODO: tempo médio de espera
        for (Elevator e : elevators) {
            System.out.println("Viagens do elevador " + e.getId() + ": " + e.getTrips());
        }
    }

    // Opção 1: o usuário cria uma pessoa e escolhe a fila
    public void createRequest() {
        System.out.print("Andar onde a pessoa está (0 a 10): ");
        int origin = keyboard.nextInt();
        if (origin < 0 || origin > 10) {
            System.out.println("Andar inválido.");
            return;
        }

        // Regra 9: dos andares 1 a 10 só é possível ir para o térreo
        int destination = 0;
        if (origin == 0) {
            System.out.print("Andar de destino (1 a 10): ");
            destination = keyboard.nextInt();
            if (destination < 1 || destination > 10) {
                System.out.println("Andar inválido.");
                return;
            }
        }

        ArrayList<Elevator> possible = possibleElevators(origin, destination);
        System.out.print("Elevadores que fazem este percurso:");
        for (Elevator e : possible) {
            System.out.print(" " + e.getId());
        }
        System.out.println();
        System.out.print("Fila de qual elevador? ");
        int elevatorId = keyboard.nextInt();

        for (Elevator e : possible) {
            if (e.getId() == elevatorId) {
                addPersonToQueue(origin, destination, elevatorId);
                return;
            }
        }
        System.out.println("Esse elevador não faz este percurso.");
    }

    // Regra dos 40%: a cada passo pode aparecer uma nova pessoa em uma fila
    private void generateRandomPerson() {
        // TODO: com 40% de probabilidade, criar uma pessoa em um andar aleatório (0 a 10)
        //  - andar 1 a 10 -> destino 0 (regra 9); andar 0 -> destino aleatório de 1 a 10
        //  - escolher um dos possibleElevators(...) e usar addPersonToQueue(...)
        //  - permitir desligar esta regra para testar só com pedidos do teclado (by pass)
    }

    // Opções 2 e 3: um instante de tempo
    public void simulateStep() {
        for (Elevator e : elevators) {
            e.step(floors);
        }
        for (Floor f : floors) {
            f.updateWaitingTimes();
        }
        generateRandomPerson();
        clock++;
    }

    public void menu() {
        int option;
        do {
            System.out.println();
            System.out.println("1 - Criar pedido");
            System.out.println("2 - Avançar simulação");
            System.out.println("3 - Avançar simulação e mostrar andares e elevadores");
            System.out.println("4 - Mostrar filas nos andares e estado dos elevadores");
            System.out.println("5 - Estatísticas");
            System.out.println("99 - Sair");
            System.out.print("Opção: ");
            option = keyboard.nextInt();

            switch (option) {
                case 1:
                    createRequest();
                    break;
                case 2:
                    simulateStep();
                    System.out.println("Relógio = " + clock);
                    break;
                case 3:
                    simulateStep();
                    showState();
                    showQueues();
                    break;
                case 4:
                    showState();
                    showQueues();
                    break;
                case 5:
                    showStatistics();
                    break;
                case 99:
                    System.out.println("Fim da simulação.");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (option != 99);
    }
}
