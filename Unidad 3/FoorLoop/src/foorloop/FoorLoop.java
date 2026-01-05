package foorloop;
public class FoorLoop {

    public static void main(String[] args) {
        for (int i = 0; i < 5; i++) {
            System.out.println("Hola - "+i);
            
            for (int j = 0; j < 2; j++){
                System.out.println("Segundo for");
                
                for (int k = 0; k < 2; k++) {
                    System.out.println("Tercer for");                    
                }
        }               
        }    
        }
    }
    

