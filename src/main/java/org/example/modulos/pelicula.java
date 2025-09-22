package org.example.modulos;

public class pelicula {
    private String titulo;
    private String genero;
    private int duracion;
    private String director;
    private String idioma;
    private int anioestreno;
    private String pais;
    private String clasificacion;//

    public pelicula() {
    }

    public pelicula(String titulo, String genero, int duracion, String director, String idioma, int aniosstreno, String pais, String clasificacion) {
        this.titulo = titulo;
        this.genero = genero;
        this.duracion = duracion;
        this.director = director;
        this.idioma = idioma;
        this.anioestreno = anioestreno;
        this.pais = pais;
        this.clasificacion = clasificacion;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    public int getanioestrenoo() {
        return anioestreno;
    }

    public void setanioestreno(int anioestreno) {
        this.anioestreno = anioestreno;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public String getClasificacion() {
        return clasificacion;
    }

    public void setClasificacion(String clasificacion) {
        this.clasificacion = clasificacion;
    }

    @Override
    public String toString() {
        return "Pelicula{" +
                "titulo='" + titulo + '\'' +
                ", genero='" + genero + '\'' +
                ", duracion=" + duracion +
                ", director='" + director + '\'' +
                ", idioma='" + idioma + '\'' +
                ", anioestreno=" + anioestreno +
                ", pais='" + pais + '\'' +
                ", clasificacion='" + clasificacion + '\'' +
                '}';
    }

}
