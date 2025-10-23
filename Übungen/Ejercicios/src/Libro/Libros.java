
package Libro;

import java.util.Scanner;

public class Libros {

    int ISBN;
    String Titulo;
    String autor;
    int numPaginas;

    public int getISBN() {
        return ISBN;
    }

    public void setISBN(int ISBN) {

        this.ISBN = ISBN;
    }

    public String getTitulo() {
        return Titulo;
    }

    public void setTitulo(String Titulo) {
        this.Titulo = Titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getNumPaginas() {
        return numPaginas;
    }

    public void setNumPaginas(int numPaginas) {
        this.numPaginas = numPaginas;
    }

    public String toString() {

        return "El libro " + getTitulo() + " con ISBN " + getISBN() + " creado por el autor " + getAutor() + " tiene " + getNumPaginas();

    }
    
    


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Libros l1 = new Libros();
        Libros l2 = new Libros();

        System.out.println("Introduce el ISBN ");
        l1.setISBN(sc.nextInt());
        System.out.println("Titulo del libro?");
        l1.setTitulo(sc.next());
        System.out.println("Nombre del autor: ");
        l1.setAutor(sc.next());
        System.out.println("Numero de Paginas ");
        l1.setNumPaginas(sc.nextInt());

        System.out.println(l1.toString());  
            System.out.println("----");
    }
}
