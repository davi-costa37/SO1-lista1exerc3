package sistemasopera;

public class Metodos3 {

    public String fverificavet(int[] vetor) {

        String resultado = "";

        for (int numero : vetor) {

            if (numero % 2 != 0) {
                resultado += numero + " é ímpar\n";
            } 
            else {
                if (numero % 10 == 0) {
                    resultado += numero + " é par e múltiplo de 10\n";
                }
            }
        }

        return resultado;
    }
}
