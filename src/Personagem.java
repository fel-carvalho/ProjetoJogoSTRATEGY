class Personagem {
    private AtaqueStrategy ataque;

    public void setAtaque(AtaqueStrategy ataque) {
        this.ataque = ataque;
    }

    public void atacar() {
        if (ataque == null) {
            System.out.println("Nenhum ataque selecionado.");
        } else {
            ataque.atacar();
        }
    }
}
