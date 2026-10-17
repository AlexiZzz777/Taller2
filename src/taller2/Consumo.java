package taller2;

public class Consumo {

	public String tipo; 
    public String consumidor;
    public String fecha;
    public double largo;
    public double ancho;
    public double litros;


    public Consumo(String tipo, String consumidor, String fecha, double valor1, double valor2) {
        this.tipo = tipo;
        this.consumidor = consumidor;
        this.fecha = fecha;
        
        if (tipo.equalsIgnoreCase("Choripan")) {
            this.largo = valor1;
            this.ancho = valor2;
            this.litros = 0;
            
        } else if (tipo.equalsIgnoreCase("Terremoto")) {
            this.litros = valor1;
            this.largo = 0;
            this.ancho = 0;
        }
    }

    // Calcula las calorias
    public double calcularKCal() {
        if (tipo.equalsIgnoreCase("Choripan")) {
            return (largo * ancho) / 3.0;
        } else if (tipo.equalsIgnoreCase("Terremoto")) {
            return litros / 0.3;
        }
        return 0; 
    }
}