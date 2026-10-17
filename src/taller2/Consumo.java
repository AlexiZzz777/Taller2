package taller2;

public class Consumo {
    private String tipo;
    private String consumidor;
    private String fecha;
    private double largo;
    private double ancho;
    private double litros;

    public Consumo(String tipo, String consumidor, String fecha, double valor1, double valor2) {
        if (!"Choripan".equalsIgnoreCase(tipo) && !"Terremoto".equalsIgnoreCase(tipo)) {
            throw new IllegalArgumentException("Tipo de consumo invalido.");
        }
        this.tipo = tipo.equalsIgnoreCase("Choripan") ? "Choripan" : "Terremoto";
        setConsumidor(consumidor);
        setFecha(fecha);
        if (this.tipo.equals("Choripan")) {
            setLargo(valor1);
            setAncho(valor2);
        } else {
            setLitros(valor1);
        }
    }

    public String getTipo() { 
        return tipo; 
    }
    public String getConsumidor() { 
        return consumidor; 
    }
    public String getFecha()
    { 
        return fecha; }
    public double getLargo() { 
        return largo; 
    }
    public double getAncho() { 
        return ancho; 
    }
    public double getLitros() { 
        return litros; 
    }

public void setConsumidor(String consumidor) {
    this.consumidor = consumidor;
}

public void setFecha(String fecha) {
    this.fecha = fecha;
}

public void setLargo(double largo) {
    if (largo > 0) {
        this.largo = largo;
    }
}

public void setAncho(double ancho) {
    if (ancho > 0) {
        this.ancho = ancho;
    }
}

public void setLitros(double litros) {
    if (litros > 0) {
        this.litros = litros;
    }
}

public double calcularKCal() {
    if (tipo.equals("Choripan")) {
        return (largo * ancho) / 3.0;
    } else if (tipo.equals("Terremoto")) {
        return (litros * 10.0) / 3.0;
    }
    return 0;
}

}
