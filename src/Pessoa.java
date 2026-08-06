public abstract class Pessoa {
    private String nome;
    private int vida;
    private int mana;
    private int vidaMaxima;

    public void setvida(int vida) {
        if (vida <= 0 && vida >= 100) {
            vida = 100;
        }
        this.vida = vida;
    }

    public void setNome(String nome) {
        if (nome != null && !nome.isBlank()) {
            this.nome = nome;
        } else {
            System.out.println("Este campo não pode ficar vazio.");
        }
    }

    public String getNome() {
        return nome;
    }

    public void setMana(int mana) {
        if (mana >= 0 && mana <= 100) {
            this.mana = mana;
        }
    }

    public void setVidaMaxima(int vidaMaxima) {
        if (vida <= 0 && vida >= 100) {
            vida = vida;

        }
        this.vidaMaxima = vidaMaxima;
    }

    public int getVida() {
        return vida;
    }

    public int getMana() {
        return mana;
    }

    public void gastarMana(int gastarMana) {
        mana = mana - gastarMana;

        System.out.println(nome + " gastou " + gastarMana + " de mana.");
        if (mana <= 0) {
            mana = 0;
        }
        System.out.println("Mana: " + mana);
    }

    public void recuperarMana(int recuperarMana) {
        mana = mana + recuperarMana;
        System.out.println(nome + " recuperou " + recuperarMana + " de mana.");
        if (mana >= 100) {
            mana = 100;
            System.out.println("Mana: " + mana);
        }
    }

    public void mostrarVida() {
        System.out.println(nome + " tem " + vida + " de vida!");
    }

    public void mostrarMana() {
        System.out.println(nome + " tem " + mana + " de mana!");
    }

    public void atacar(int dano, Pessoa inimigo) {
        System.out.println(nome + " atacou " + inimigo.nome + " causando " + dano + " de dano");
        inimigo.receberDano(dano);
    }

    public void receberDano(int dano) {
        System.out.println(nome + " recebeu " + dano + " de dano.");
        vida = vida - dano;
        if (vida <= 0) {
            vida = 0;
            System.out.println(nome + " morreu!");
        }
    }

    public void curar(int cura) {
        System.out.println(nome + " curou " + cura + " de vida.");
        vida = vida + cura;
        if (vida >= 100) {
            vida = 100;
        }
    }

    public static void main(String[] args) {

    }
}