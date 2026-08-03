public class Mago extends Pessoa {

    public void bolaDeFogo(Pessoa inimigo) {
        if (getMana() >= 50) {
            gastarMana(50);
            atacar(50, inimigo);
            System.out.println(getNome() + " acertou bola de fogo em :" + inimigo.getNome());
        } else System.out.println("Mana insuficiente!");
    }

    public static void main(String[] args) {

    }
}