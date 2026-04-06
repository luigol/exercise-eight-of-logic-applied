#include <stdio.h>

int main() {

    // Negacao

    int marcou = 0;
    int naoMarcou = !marcou; // !0 = 1

    int titular = 1;
    int reserva = !titular; // !1 = 0

    // Conjuncao

    int venceu = 1, semCartao = 1;
    int destaque = venceu && semCartao; // 1 && 1 = 1

    int perdeu = 0, emCasa = 1;
    int favorito = perdeu && emCasa; // 0 && 1 = 0

    // Disjuncao

    int suspenso = 0, lesionado = 1;
    int fora = suspenso || lesionado; // 0 || 1 = 1

    int expulso = 0, machucado = 0;
    int desfalque = expulso || machucado; // 0 || 0 = 0

    return 0;
}
