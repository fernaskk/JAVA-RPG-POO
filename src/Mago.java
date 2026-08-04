public class Mago extends Pessoa {

    public void bolaDeFogo(Pessoa inimigo) {
        final int CUSTOMANA = 100;
        final int DANO = 150;

        if (getMana() >= 100) {
            gastarMana(CUSTOMANA);
            atacar(DANO, inimigo);
            System.out.println(getNome() + " acertou bola de fogo em :" + inimigo.getNome());
        } else System.out.println("Mana insuficiente!");
    }

    public static void main(String[] args) {

    }
}