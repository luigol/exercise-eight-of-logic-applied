public class Exercicio8 {
    public static void main(String[] args) {

        // Negacao

        boolean marcou = false;
        boolean naoMarcou = !marcou; // !false = true (1)

        boolean titular = true;
        boolean reserva = !titular; // !true = false (0)

        // Conjuncao

        boolean venceu = true, semCartao = true;
        boolean destaque = venceu && semCartao; // true && true = true (1)

        boolean perdeu = false, emCasa = true;
        boolean favorito = perdeu && emCasa; // false && true = false (0)

        // Disjuncao

        boolean suspenso = false, lesionado = true;
        boolean fora = suspenso || lesionado; // false || true = true (1)

        boolean expulso = false, machucado = false;
        boolean desfalque = expulso || machucado; // false || false = false (0)
    }
}
