package Exercise_1;

public class Cuadrilatero {

    //Atributos
    private float lado1;
    private float lado2;

    // Metodos
    //Metodo Constructor 1 (Cuadrilatero)
    public Cuadrilatero(float lado1, float lado2) {
        this.lado1 = lado1;
        this.lado2 = lado2;
    }

    //Metodo Constructor 2 (Cuadrado)
    public Cuadrilatero(float lado1) {
        this.lado1 = this.lado2 = lado1;
    }

    //Metodo getPerimetro
    public float getPermietro() {
        float perimetro = 2 * (lado1 + lado2);
        return perimetro;
    }

    //Metodo getArea
    public float getArea() {
        float area = (lado1 * lado2);
        return area;
    }

}
