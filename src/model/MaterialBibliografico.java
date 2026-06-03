package model;

public class MaterialBibliografico {
    protected String codigo;
    protected String titulo;
    protected boolean disponible;
    protected boolean sePuedePrestar;

    public boolean sePuedePrestar(boolean puede){
        sePuedePrestar = puede;
        return sePuedePrestar;
    }

    //se genero similar al metodo toString
    public String mostrarInfo() {
        return "MaterialBibliografico [codigo=" + codigo + ", titulo=" + titulo + ", disponible=" + disponible
                + ", sePuedePrestar=" + sePuedePrestar + "]\n";
    }
    //Metodo para construir meotodos de la clase:MaterialBibliografico
    public MaterialBibliografico(String codigo, String titulo, boolean disponible, boolean sePuedePrestar) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.disponible = disponible;
        this.sePuedePrestar = sePuedePrestar;
    }

}//Cierre de la clase
