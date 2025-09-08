package reproduccion;

public class Main {
    public static void main(String[] args) {
        ListaReproduccion lista = new ListaReproduccion();

        lista.agregarCancion(new Cancion("Imagine", "John Lennon"));
        lista.agregarCancion(new Cancion("Bohemian Rhapsody", "Queen"));
        lista.agregarCancion(new Cancion("Billie Jean", "Michael Jackson"));
        lista.agregarCancion(new Cancion("Smells Like Teen Spirit", "Nirvana"));

        lista.mostrarLista();

        System.out.println("\n▶ Reproduciendo actual: " + lista.actual());
        System.out.println("▶ Siguiente: " + lista.siguiente());
        System.out.println("▶ Siguiente: " + lista.siguiente());
        lista.mostrarLista();

        System.out.println("\n⏮ Anterior: " + lista.anterior());
        lista.mostrarLista();

        System.out.println("\n🔄 Moviendo canción 0 a la posición 2...");
        lista.moverCancion(0, 2);
        lista.mostrarLista();
    }
}

