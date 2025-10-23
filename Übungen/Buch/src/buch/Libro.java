
package buch;


public class Libro {
    
    private int RIF;
    private String autor;
    private String cooperadores;
    private String patrocinadores;
    private String opiniones;
    private int numPaginas;
    private int Fecha;
   
    public Libro (int xRif, String xautor, String xcooperadores, String xpatrocinadores, String xopiniones, int xnumPaginas, int xFecha){
       RIF=xRif;
       autor=xautor;      
       cooperadores=xcooperadores;
       patrocinadores=xpatrocinadores;          //????
       opiniones=xopiniones;
       numPaginas=xnumPaginas;
       Fecha=xFecha;
       
    }

    public int getRIF() {
        return RIF;
    }

    public void setRIF(int xRIF) {
        RIF = xRIF;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String xautor) {
        autor = xautor;
    }

    public String getCooperadores() {
        return cooperadores;
    }

    public void setCooperadores(String cooperadores) {
        this.cooperadores = cooperadores;
    }

    public String getPatrocinadores() {
        return patrocinadores;
    }

    public void setPatrocinadores(String patrocinadores) {
        this.patrocinadores = patrocinadores;
    }

    public String getOpiniones() {
        return opiniones;
    }

    public void setOpiniones(String opiniones) {
        this.opiniones = opiniones;
    }

    public int getNumPaginas() {
        return numPaginas;
    }

    public void setNumPaginas(int numPaginas) {
        this.numPaginas = numPaginas;
    }

    public int getFecha() {
        return Fecha;
    }

    public void setFecha(int Fecha) {
        this.Fecha = Fecha;
    }
   
   
    @Override
    public String toString(){
        return ("El "+RIF+" numero de RIF, indica que el libro creado por"+autor+" tiene diferentes cooperadores a nivel mundial como por ejemplo: "+cooperadores+" y patrocinadores como"+patrocinadores+" sin embargo, hay muchas opiniones"
                + " al respecto, sobre todo por la gente joven, es decir... opiniones como: "+opiniones+" en conclusion es que el libro tiene una muchas paginas es increible que con "+numPaginas+" la gente "
                + " tenga que seguir hablando del numero: "+Fecha+"");
    }
    
}
