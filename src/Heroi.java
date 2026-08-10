public class Heroi extends Pessoa {


    @Override
    public void atacar(int dano, Pessoa inimigo) {
        System.out.println("heroi atacou " + inimigo.getNome() + " com espada causando " + dano + " de dano.");
        System.out.println("Vida do inimigo:" + inimigo.getVida());

    }

    public void giroComEspada(Pessoa inimigo) {
        final int CUSTOMANA = 67;
        final int DANO = 50;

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