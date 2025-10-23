import java.util.Arrays;
import java.util.Comparator;

public class biblioteca {
    public void ordenarPorAño(publicacion[] lista) {
        Arrays.sort(lista, new Comparator<publicacion>() {
            @Override
            public int compare(publicacion p1, publicacion p2) {
                return Integer.compare(p2.getañoPublicacion(), p1.getañoPublicacion());
            }
        });
    }
    public publicacion buscarPorTitulo(publicacion[] lista, String titulo) throws publicacionNoEncontradaException {
        for (publicacion pub : lista) {
            if (pub.gettitulo().equalsIgnoreCase(titulo)) {
                return pub;
            }
        }
        throw new publicacionNoEncontradaException("Publicación con título '" + titulo + "' no encontrada.");
    }
}
