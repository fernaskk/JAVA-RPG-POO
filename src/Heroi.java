public class Heroi extends Pessoa {

    public void giroComEspada(Pessoa inimigo) {
        final int CUSTOMANA = 100;
        final int DANO = 150;

        if (getMana() >= 100) {
            gastarMana(CUSTOMANA);
            atacar(DANO, inimigo);
            System.out.println(getNome() + " usou giro com espada em " + inimigo.getNome());
        } else {
            System.out.println("Mana insuficiente!");

        }
    }

    public static void main(String[] args) {

    }
}