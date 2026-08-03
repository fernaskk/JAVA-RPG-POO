public class RpgPoo {
    public static void main(String[] args) {

        Monstro monstro = new Monstro();
        Mago mago = new Mago();
        Heroi heroi = new Heroi();

        heroi.setNome("Heroi");
        heroi.setvida(100);
        heroi.setMana(100);

        mago.setNome("Mago");
        mago.setvida(150);
        mago.setMana(200);

        monstro.setNome("Dragão");
        monstro.setvida(250);
        monstro.setMana(250);

        heroi.giroComEspada(mago);
    }
}
