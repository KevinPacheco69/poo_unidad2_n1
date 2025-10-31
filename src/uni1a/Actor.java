package uni1a;

public class Actor {
    private String nombre;
    private String personaje;

    public Actor(String nombre, String personaje) {
        this.nombre = nombre;
        this.personaje = personaje;
    }

    public void mostrarInfo() {
        System.out.println("Actor: " + nombre + " interpreta a " + personaje);
    }
}
