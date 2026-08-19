public class Heroi extends Pessoa {

    @Override
    public void atacar(int dano, Pessoa inimigo) {
        System.out.println("heroi atacou " + inimigo.getNome() + " com espada causando " + dano + " de dano.");
        System.out.println("Vida do inimigo:" + inimigo.getVida());
        inimigo.receberDano(dano);

    }

    public void giroComEspada(Pessoa inimigo) {
        final int CUSTO_MANA = 67;
        final int DANO = 50;

        if (getMana() >= CUSTO_MANA) {
            gastarMana(CUSTO_MANA);
            atacar(DANO, inimigo);
            System.out.println(getNome() + " usou giro com espada em " + inimigo.getNome());
        } else {
            System.out.println("Mana insuficiente!");

        }
    }

    public static void main(String[] args) {

    }
}