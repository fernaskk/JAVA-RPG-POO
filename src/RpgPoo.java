public class RpgPoo {
    public static void main(String[] args) {

        Pessoa p1 = new Heroi();
        Pessoa p2 = new Mago();
        Pessoa p3 = new Monstro();

        p1.setNome("Heroi");
        p1.setVidaMaxima(100);
        p1.setvida(100);
        p1.setManaMaxima(100);
        p1.setMana(100);

        p2.setNome("Mago");
        p2.setVidaMaxima(150);
        p2.setvida(150);
        p2.setManaMaxima(200);
        p2.setMana(200);

        p3.setNome("Dragão");
        p3.setVidaMaxima(250);
        p3.setvida(250);
        p3.setManaMaxima(250);
        p3.setMana(250);

        p2.gastarMana(50);
        p2.mostrarMana();

        p2.recuperarMana(100);
        p2.mostrarMana();

    }
}
