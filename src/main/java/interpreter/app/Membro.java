package interpreter.app;

public class Membro {

    private int livrosLidos;
    private int resenhas;

    public int getLivrosLidos() {
        return livrosLidos;
    }

    public void setLivrosLidos(int livrosLidos) {
        this.livrosLidos = livrosLidos;
    }

    public int getResenhas() {
        return resenhas;
    }

    public void setResenhas(int resenhas) {
        this.resenhas = resenhas;
    }

    public double calcularPontuacao() {
        return Clube.calcularPontuacao(this.livrosLidos, this.resenhas);
    }
}
