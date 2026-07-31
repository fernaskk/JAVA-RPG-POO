public class rpgPoo {
    public static void main(String[] args) {

        Pessoa monstro = new Pessoa();
        Pessoa mago = new Pessoa();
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
