/*
 * Simulador de elevadores (máquina de estados)
 * Fundamentos de Programação 2026/2027
 *
 * Grupo:
 *   [nome], 201902549
 *   [nome], [número de estudante]
 *   [nome], [número de estudante]
 * Laboratório: [nome do professor ou número do lab]
 *
 * COMO OS ELEVADORES FUNCIONAM
 *
 * O prédio tem o térreo e mais 10 andares. O elevador 1 atende o térreo e os andares 1 a 5,
 * o elevador 2 atende o térreo e os andares 6 a 10, e o elevador 3 atende todos. Cada um
 * leva no máximo 6 pessoas.
 *
 * Para criar um pedido, o usuário digita o andar onde a pessoa está. Quem está nos andares
 * 1 a 10 só pode descer para o térreo (regra 9). Quem está no térreo escolhe o destino, de
 * 1 a 10. Depois o usuário escolhe a fila de um dos elevadores que passam pelos dois andares,
 * e a pessoa fica nessa fila até embarcar (regra 8).
 *
 * Cada passo da simulação vale uma unidade de tempo. Em cada passo, cada elevador muda de
 * estado uma vez, nesta ordem:
 *   1. Se alguém lá dentro chegou ao destino, o elevador fica DESEMBARCANDO e essas pessoas
 *      saem.
 *   2. Se não, e há gente na fila dele neste andar indo no mesmo sentido de quem está
 *      dentro, ele fica EMBARCANDO e entram quantos couberem.
 *   3. Se não, anda um andar (SUBINDO ou DESCENDO). Com passageiros, vai para o destino do
 *      primeiro que entrou. Vazio, vai para o andar mais próximo onde alguém espera por ele.
 *   4. Se não há nada para fazer, fica PARADO no andar onde está.
 * Por isso, desembarcar e embarcar no mesmo andar leva 2 passos (regra 7).
 *
 * As mudanças de estado seguem a tabela do enunciado. Acrescentamos PARADO -> EMBARCANDO,
 * para quando a pessoa chama o elevador no andar onde ele já está parado, e deixamos o
 * elevador continuar SUBINDO ou DESCENDO de um andar para o outro. Para trocar de sentido,
 * ele para primeiro.
 *
 * Contamos uma viagem cada vez que um elevador começa a andar. Depois que os elevadores se
 * movem, o tempo de espera de quem continua na fila aumenta 1 (regra 6).
 *
 * TODO: explicar a regra das chegadas aleatórias (40%) e como desligá-la (by pass).
 */
package pt.ips.elevators;

public class MainApp {
    public static void main(String[] args) {
        Building building = new Building();
        building.menu();
    }
}
