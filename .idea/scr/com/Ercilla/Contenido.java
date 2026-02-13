package com.Ercilla;

public class Contenido {
    public abstract class Contenido{
    private String titulo;
    private int duracion;

    public Contenido (String titulo,int duracion){
    this.titulo = titulo;
    this.duracion = duracion;
    }

    public String getTitulo(){
    return titulo;
    }

    public int getDuracion(){
        return duracion;
    }

    public void setTitulo(String titulo){
        this.titulo = titulo;
    }

    public void setDuracion(int duracion){
        this.duracion = duracion;
    }

    //Metod de la clase
    public void reproducir(){
        System.out.println("Reproduciendo: " + titulo);
    }
    public abstract String getTipo();
    }
}
