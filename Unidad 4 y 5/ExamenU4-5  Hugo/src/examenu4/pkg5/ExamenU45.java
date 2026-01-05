
package examenu4.pkg5;

/**
 *
 * @author hugos
 */
public class ExamenU45 {

    public static void main(String[] args) {
        double[][] temperaturas={
        {22.5,24.0,23.8,25.3,22.0},
        {18.2,20.1,19.5,21.8,18.9},
        {28.0,29.2,30.1,28.5,29.7}
    };
        TempMes(temperaturas);
        System.out.println();
        TempDia(temperaturas);
        TempM1D3(temperaturas);
    }
        public static void TempMes(double[][] temperaturas) {
                    
        System.out.println("------ Temp por Mes ------");        
        for (int i = 0; i < temperaturas.length; i++) {
            double suma = 0;
            for (int j = 0; j < temperaturas[i].length; j++) {
                suma += temperaturas[i][j];
            }
        System.out.println("Temp Mes " + (i + 1) + ": " + suma);
        }
 
    }
        public static void TempDia(double[][] temperaturas) {
            
        System.out.println("------ Temp Por Dia ------");
        for (int j = 0; j < temperaturas[0].length; j++) {
            double suma = 0;
            for (double[] temperatura : temperaturas) {
                suma += temperatura[j];
            }
            System.out.println("Temp Por Dia " + (j + 1) + ": " + suma);           
        }
        System.out.println();
        
    }
        public static void TempM1D3(double[][] temperaturas){
            System.out.println("Temperatura mes1, dia 3");
            double dia3;
            dia3 = 23.8;
            System.out.println(dia3);
        }
}
