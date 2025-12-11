/*
aqui recibimos lo que nos envia el cliente.
separamos cada parte de la peticion y las guardamos en variables.
 */
public class Peticion {

    private String version;
    private String comando;
    private String cadenas;

    // Constructor que recibe la línea completa
    public Peticion(String linea) {

        String[] partes = linea.split("\\|", 3);

        this.version = partes[0].trim();
        this.comando = partes[1].trim();
        this.cadenas = partes[2].trim();
    }

    // getters
    public String getVersion() {
        return version;
    }

    public String getComando() {
        return comando;
    }

    public String getCadenas() {
        return cadenas;
    }
}
