package ranking;

import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;

public class RankingService {
    private Set<Deportista> ranking;

    public RankingService() {
        this.ranking = new TreeSet<>(
                Comparator.comparingInt(Deportista::getPuntaje).reversed()
                        .thenComparing(Deportista::getApellido)
        );
    }

    public void agregarDeportista(Deportista d) {
        ranking.add(d);
        System.out.println("Agregado: " + d);
    }

    public void mostrarTop(int n) {
        System.out.println("=== TOP " + n + " DEPORTISTAS ===");
        ranking.stream()
                .limit(n)
                .forEach(System.out::println);
    }
}

