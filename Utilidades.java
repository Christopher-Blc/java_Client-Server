import java.util.Arrays;

public class Utilidades {

    public String[] Ordenar(String[] palabras) {

        String[] copiaArray = palabras.clone();
        Arrays.sort(copiaArray);
        return copiaArray;

    }

}
