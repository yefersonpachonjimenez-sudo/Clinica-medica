public class Paciente {

    // ATRIBUTOS
    private String nombre;
    private int edad;
    private double peso;
    private double presionArterial;
    private boolean estable;

    //constructor vacio

    public Paciente() {
    }

    //constructor

    public Paciente(String nombre, int edad, double peso, double presionArterial, boolean estable) {
        this.nombre = nombre;
        this.edad = edad;
        this.peso = peso;
        this.presionArterial = presionArterial;
        this.estable = estable;
    }

    //Set and Get


    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public double getPresionArterial() {
        return presionArterial;
    }

    public void setPresionArterial(double presionArterial) {
        this.presionArterial = presionArterial;
    }

    public boolean isEstable() {
        return estable;
    }

    public void setEstable(boolean estable) {
        this.estable = estable;
    }

    // to string


    @Override
    public String toString() {
        return "Paciente{" +
                "nombre='" + nombre + '\'' +
                ", edad=" + edad +
                ", peso=" + peso +
                ", presionArterial=" + presionArterial +
                ", estable=" + estable +
                '}';
    }

    //metodos

    public boolean Estable() {
        estable = true;
        return true;
    }//aumentar peso

    public void Alimentar(double cantidad) {
        if (cantidad <= 0) {
            System.out.println("Cantidad digitada negativa: ");
        } else {
            this.peso = this.peso + cantidad;
        }
    }

    //disminuir peso
    public void disminuirPeso(double cantidad) {
        if (cantidad <= 0) {
            System.out.println("Cantidad inválida");
        } else if (cantidad > this.peso) {
            System.out.println("No se puede disminuir más del peso actual");
        } else {
            this.peso = this.peso - cantidad;
        }
    }

    //cumplir años
    public int cumplirAños() {
        return edad++;
    }

    //aumentar presion
    public void subirPresion(double valor) {
        if (valor > 0) {
            this.presionArterial += valor;
        }
    }

    //disminuir presion
    public void bajarPresion(double valor) {
        if (valor > 0) {
            if (valor <= this.presionArterial) {
                this.presionArterial -= valor;
            } else {
                System.out.println("No se puede bajar más de la presión actual");
            }
        } else {
            System.out.println("Valor inválido");
        }
    }

    //empeorar estado
    public void empeorarEstado() {
        this.estable = false;
    }

    //mejorar estado
    public void mejorarEstado() {
        this.estable = true;
    }

    // mostar Historia clinica
    public void mostrarHistoriaClinica() {
        System.out.println("===== HISTORIA CLÍNICA =====");
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Peso: " + peso + " kg");
        System.out.println("Presión arterial: " + presionArterial);
        System.out.println("Estado: " + (estable ? "Estable" : "Crítico"));
    }

}