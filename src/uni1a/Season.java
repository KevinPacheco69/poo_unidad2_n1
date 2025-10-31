package uni1a;

public class Season {
    private int numero;
    private int cantidadEpisodios;

    public Season(int numero, int cantidadEpisodios) {
        this.numero = numero;
        this.cantidadEpisodios = cantidadEpisodios;
    }

    public void mostrarInfo() {
        System.out.println("Temporada " + numero + " - Episodios: " + cantidadEpisodios);
    }
}


