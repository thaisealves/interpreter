package interpreter.app;

public class Clube {

    public static String formula = "livrosLidos * 2 + resenhas";

    public static double calcularPontuacao(int livrosLidos, int resenhas) {
        String expressao;
        expressao = formula.replace("livrosLidos", Integer.toString(livrosLidos));
        expressao = expressao.replace("resenhas", Integer.toString(resenhas));
        InterpretadorExpressao interpretador = new InterpretadorExpressoesAritmeticas(expressao);
        return interpretador.interpretar();
    }
}
