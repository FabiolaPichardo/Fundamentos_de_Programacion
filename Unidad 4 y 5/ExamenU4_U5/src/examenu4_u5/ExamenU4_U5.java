package examenu4_u5;

public class ExamenU4_U5 {

    public static void main(String[] args) {

        //ARREGLO DE VENTAS
        double[][] ventas = {
            {1500.0, 2200.0, 1800.0, 2000.0},
            {1200.0, 2800.0, 2100.0, 1900.0},
            {1600.0, 1900.0, 2200.0, 2300.0}
        };

        System.out.println("VENTA DE PRODUCTOS");
        System.out.println();

        //Llamar métodos
        PromVentaMensual(ventas);
        PromVentaProducto(ventas);
    
       //IMPRIMIR CUANTO SE VENDIÓ DEL PRODUCTO 3 EN EL MES 2 
        System.out.println("En el mes 2, la venta del producto 3 fue: $" + ventas[2][1]);

    }

    //METODO PROMEDIO DE VENTAS MENSUAL
    public static void PromVentaMensual(double[][] ventaM) {
        System.out.println("=== PROMEDIO DE VENTAS MENSUAL === ");
        for (int i = 0; i < ventaM.length; i++) {
            double suma = 0;
            for (int j = i; j < ventaM[i].length; j++) {
                suma += ventaM[i][j];
            }
            double promedioMes = suma / ventaM[i].length;
            System.out.println("Mes  " + (i + 1) + ": $ " + promedioMes);
        }
        System.out.println();
    }


//METODO PROMEDIO VENTAS POR PRODUCTO
    public static void PromVentaProducto(double [][]ventaP) {
        System.out.println("=== PROMEDIO DE VENTAS POR PRODUCTO === ");
        for (int i = 0; i < ventaP.length; i++) {
             double suma = 0;
            for (int j = i; j < ventaP[i].length; j++) {
                suma += ventaP[i][j];
            }
            double promedio = suma / ventaP[i].length;
            System.out.println("Producto  " + (i + 1) + ": $ " + promedio);
        }
        System.out.println();
    }
}

