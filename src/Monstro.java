public class Monstro extends Pessoa {

    @Override
    public void atacar(int dano, Pessoa inimigo) {
        System.out.println("Dragão acertou " + inimigo.getNome() + " com garras causando " + dano + " de dano.");
        inimigo.receberDano(dano);
    }

    public void mordida(Pessoa inimigo) {
        final int CUSTO_MANA = 100;
        final int DANO = 75;

        if (getMana() >= CUSTO_MANA) {
            gastarMana(CUSTO_MANA);
            atacar(DANO, inimigo);
            System.out.println(getNome() + " mordeu " + inimigo.getNome());
        } else {
            System.out.println("Mana insuficiente!");
        }

    }

    public static void main(String[] args) {
    }
}