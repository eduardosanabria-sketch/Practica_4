package practica4;

/*
 * Nombre:Sanabria Ojeda Eduardo Adrian
 * Matricula:1190241
 * Practica #2
 * 
 */
import java.util.ArrayList;
public class Catalogo {
private ArrayList<Pelicula> peliculas;

public Catalogo(){
    peliculas = new ArrayList<>();
}
public void agregarPelicula(Pelicula pelicula){
    peliculas.add(pelicula);
}
public String getPeliculas() {
    if (peliculas.isEmpty()) {
        return "El catálogo está vacío";
    } else {
        StringBuilder sb = new StringBuilder();
        for (Pelicula i : peliculas) {
            sb.append(i.getInformacion()).append("\n");
        }
        return sb.toString().trim();
    }
}

public String buscarPeliculaPorTitulo(String titulo){
    for(Pelicula p : peliculas){
        if (p.getTitulo().equalsIgnoreCase(titulo)){
            return p.getInformacion();
        }
    }
    return "No se encontró la película con título: " + titulo;
}

public int getNumeroPeliculas() {
    return peliculas.size();
}

@Override
    public String toString() {
        if (peliculas.isEmpty()) {
            return "El catálogo está vacío.";
        }
        StringBuilder sb = new StringBuilder("Catálogo de Películas:\n");
        for (Pelicula p : peliculas) {
            sb.append(p.getInformacion()).append("\n");
        }
        return sb.toString();
    }

}
