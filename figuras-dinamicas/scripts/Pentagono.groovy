import com.example.figuras.model.Figura

class Pentagono implements Figura {
    double lado
    double apotema

    Pentagono(double lado, double apotema) {
        this.lado = lado
        this.apotema = apotema
    }

    double calcularArea() {
        return (5 * lado * apotema) / 2
    }

    double calcularPerimetro() {
        return 5 * lado
    }
}
