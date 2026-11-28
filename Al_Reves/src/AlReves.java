public class AlReves {
    public static void main (String[] args){
        int[] numeros = {5, 12, 7, 20, 33, 8, 15, 27, 40, 3};
        mostrarArreglo("--ARREGLO ORIGINAL--",numeros);
        invertirArreglo(numeros);
        mostrarArreglo("--ARREGLO INVERTIDO--",numeros);
        imprimirPosicion(20,buscarNumero(20,numeros));
        imprimirPosicion(99,buscarNumero(99,numeros));
    }
    static void mostrarArreglo (String mensaje, int [] num){
        System.out.println(mensaje);
        for (int i = 0; i < num.length; i++) {
            System.out.printf("[ "+num[i]+" ]  ");
        }
        System.out.println(" ");
    }
    static void invertirArreglo (int [] num){
        int numIzquierdo = 0;
        int numDerecho = num.length -1;
        int guardar;

        while (numIzquierdo < numDerecho){
            guardar = num [numIzquierdo];
            num [numIzquierdo] = num [numDerecho];
            num [numDerecho] = guardar;
            numIzquierdo++;
            numDerecho--;
        }
    }
    static int buscarNumero (int numBuscar, int [] num){
        for (int i = 0; i < num.length; i++) {
            if (num[i] == numBuscar){
                return i+1;
            }
        }
        return -1;
    }
    static void imprimirPosicion (int numBuscar, int posicion){
        if (posicion !=1){
            System.out.println("El numero "+numBuscar+" esta en la posición : "+posicion);
        }else {
            System.out.println("El numero "+numBuscar+" no esta en el arreglo ("+posicion+ ")");
        }
    }
}
