import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        int[][] arrBia;
        //Inicializar
        arrBia = new int[4][4];
        int[][] arrBib = new int[4][4];

        //Declaracion Literal

        int[][] arrBic ={
                {1,2,3,4},
                {1,2,3,4},
                {1,2,3,4},
                {1,2,3,4}
        };


        System.out.println(arrBia[1][1]);
        System.out.println(arrBic[0][3]);

        //Modifciar mediante la coordenada
        arrBic[0][0] = 4;

        //Recorrido con foreach
        for (int[] fila : arrBic){

            for (int valor : fila){
                System.out.print(valor);
            }

            System.out.println();
        }

        System.out.println(arrBic.length);
        //Recorrido con for normal
        for (int i = 0; i < arrBic.length; i++){
            for (int j = 0; j < arrBic.length; i++){
                System.out.println(arrBic[i][j]);

            }

            System.out.println();
        }

        //Arreglo irregular
        int[][] arrBijagge ={
                {1,2},
                {1,2,3,4},
                {1,2,3},
                {1,2,3}
        };

        System.out.println(Arrays.toString(arrBijagge[0]));

        for (int i = 0; i < arrBijagge.length; i++){
            for (int j = 0; j < arrBijagge[i].length; i++){
                System.out.println(arrBic[i][j]);
            }

            System.out.println();
        }

        //Recorrido con foreach
        System.out.println("****************************");
        for (int[] fila : arrBijagge){

            for (int valor : fila){
                System.out.print(valor);
            }

            System.out.println();
        }

        }
    }
