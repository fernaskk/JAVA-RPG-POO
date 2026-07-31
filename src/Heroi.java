public class Heroi extends Pessoa {

    public void giroComEspada(Pessoa inimigo) {
        if (getMana() >= 67) {
            gastarMana(67);
            atacar(50,inimigo);
            System.out.println(nome + " usou giro com espada em " + inimigo.nome);
        } else{
            System.out.println("Mana insuficiente!");

        }
    }

    public static void main(String[] args) {

    }
}