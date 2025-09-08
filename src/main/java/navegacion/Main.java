package navegacion;

public class Main {
    public static void main(String[] args) {
        Navegador navegador = new Navegador();

        navegador.visitarPagina("google.com");
        navegador.visitarPagina("openai.com");
        navegador.visitarPagina("github.com");

        navegador.irAtras();    // vuelve a openai
        navegador.irAtras();    // vuelve a google
        navegador.irAdelante(); // va a openai
        navegador.visitarPagina("stackoverflow.com"); // limpia adelante
        navegador.irAtras();    // vuelve a openai
    }
}

