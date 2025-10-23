public class publicacion{
 private String codigo;
 private String titulo;
 private int añoPublicacion;

 public publicacion(String codigo,String Titulo,int añoPublicacion){
     this.codigo=codigo;
     this.titulo=titulo;
     this.añoPublicacion=añoPublicacion;
 }
  public String getCodigo(){
   return codigo;
  }

  public String gettitulo(){
    return titulo;
 }
  public int getañoPublicacion (){
    return añoPublicacion;
  }

  public String mostrarDatos() {
    return "Publicación " + codigo + "–" + titulo + "– Año:" + añoPublicacion;
}

}