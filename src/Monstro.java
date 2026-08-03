public class Monstro extends Pessoa {

    public void soproDeFogo(Pessoa inimigo){

        if(getMana() >= 100){
            gastarMana(100);
            atacar(150, inimigo);
            System.out.println(getNome() + " usou sopro de fogo em " + inimigo.getNome());
        } else {
            System.out.println("Mana insuficiente!");
        }

    }

    public static void main(String[] args) {
    }
}