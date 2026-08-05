public class Mago extends Pessoa {

    @Override
    public void atacar(int dano, Pessoa inimigo) {
        System.out.println("Mago lançou feitiço em " + inimigo.getNome() + " causando " + dano + " de dano");
        inimigo.receberDano(dano);
    }

    public void bolaDeFogo(Pessoa inimigo) {
        final int CUSTOMANA = 50;
        final int DANO = 50;

        if (getMana() >= 100) {
            gastarMana(CUSTOMANA);
            atacar(DANO, inimigo);
            System.out.println(getNome() + " acertou bola de fogo em :" + inimigo.getNome());
        } else System.out.println("Mana insuficiente!");
    }

    public static void main(String[] args) {

    }
}