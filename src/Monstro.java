public class Monstro extends Pessoa {

    public void soproFogo(Pessoa inimigo) {
        if (getMana() >= 100) {
            gastarMana(100);
            atacar(100, inimigo);
        } else {
            System.out.println("Mana insuficiente!");
        }
        System.out.println(nome + " acertou sopro de fogo em " + inimigo.nome);
    }

    public static void main(String[] args) {
    }
}