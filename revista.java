public class revista extends publicacion{
private int numeroEdicion;

public revista(String codigo,String titulo,int añoPublicacion,int numeroEdicion){
 super(codigo,titulo,añoPublicacion);
this.numeroEdicion=numeroEdicion;
}

public int getNumeroEdicion() {
    return numeroEdicion;
}
public void setNumeroEdicion(int numeroEdicion) {
    this.numeroEdicion = numeroEdicion;
}

@Override
public String mostrarDatos() {
    return "Revista: " + gettitulo() + " – Edición N° " + numeroEdicion + " – Año: " + getañoPublicacion();
}
}






