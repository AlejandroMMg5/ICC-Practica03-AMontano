/**
 * Simula una contestadora que almacena un numero fijo de objetos
 * permite agregar mensajes, escucharlos e interactuar
 * mediante un menu en consola
 * @see  Mensaje
 * @author Alejandro Montaño Mauro
 * @version 1.0
 */
import java.util.Scanner;


public class Contestadora{

    /** Espacios de almacenamiento; una posicion */
    private Mensaje[] mensajes;

    // inicio constructores 
    /**
     * Construye una contestadora con capacidad para 10 mensajes
     */
    public Contestadora (){
        mensajes = new Mensaje[10];
    }

    /**
     * Construye una contestadora con la capacidad especificada
     *
     * @param a numero maximo de mensajes que puede almacenar
     */
    public Contestadora (int a){
        mensajes = new Mensaje[a];
    }


    /**
     * guarda un mensaje en la primera posicion que este vacia o que contenga
     * un mensaje ya escuchado, el cual se sobrescribe. si no hay ninguna
     * imprime un aviso de que la contestadora esta llena
     *
     * @param msj mensaje que se  almacena
     */
    public void agregarMensaje(Mensaje msj){
        boolean agregado = false;
        for (int i = 0; i < mensajes.length && !agregado; i++){
            if(mensajes[i] == null || mensajes[i].fueEscuchado() == true){
                mensajes[i] = msj;
                agregado = true;
            } 
        }
        if(!agregado){
                 System.out.println("La Contestadora esta llena!");
            }
    }
    

     /**
     * Imprime el mensaje no escuchado que ocupa la posicion mas alta del
     * arreglo y lo marca como escuchado. esa posicion no siempre corresponde
     * al mensaje mas reciente, pues se reutilizan los espacios de mensajes ya
     * escuchados. si no hay mensajes nuevos, imprime un aviso
     */
    public void escucharMensaje(){
        boolean verifica = false;
        for(int i = (mensajes.length)-1; i >= 0 && !verifica; i--){
            if(mensajes[i] != null && mensajes[i].fueEscuchado() == false){
            System.out.println(mensajes[i].escuchar());
            verifica = true;
            }
               
        }
        if (!verifica){
            System.out.println("No hay mensajes nuevos");
        }
    
    }


    /**
     * Imprime, en orden de posicion, todos los mensajes no escuchados y los
     * marca como escuchados. al final muestra cuantos se escucharon, o un
     * aviso si no habia mensajes nuevos
     */
    public void escucharMensajes(){
        int escuchados = 0;
        for(int i = 0; i < mensajes.length; i++){
            if(mensajes[i] != null && mensajes[i].fueEscuchado() == false){
                escuchados++;
                System.out.println("Mensaje " + escuchados + ": " + mensajes[i].escuchar());
            }
        }
        if (escuchados == 0) {
        System.out.println("No hay mensajes");
        } else {
            System.out.println(escuchados + " mensaje(s) escuchados");
        }
    }


     // auxiliares

    /**
     * Muestra el menu de la contestadora y lee la opcion elegida.
     *
     * @param in lector de la entrada del usuario
     * @return el numero entero introducido, que puede no ser una opcion valida
     */
    public static int menuContestadora(Scanner in){
         System.out.println("Contestadora");
         System.out.println("1. Agregar mensaje");
         System.out.println("2. Revisar mensaje reciente");
         System.out.println("3. Revisar mensajes");
         System.out.println("4. Salir");
         System.out.println("Seleccione la opcion");
         return in.nextInt(); 
    }
    /**
     * Punto de entrada del programa. Crea una contestadora de 10 mensajes y
     * repite el menu hasta que el usuario elige salir (opcion 4).
     *
     * @param args argumentos de linea de comandos, no se utilizan
     */
    public static void main(String [] args){
        Scanner in = new Scanner(System.in);
        Contestadora contestadora = new Contestadora();
        int opcion;

        do {
            opcion = menuContestadora(in);
            switch (opcion) {
                case 1:
                    in.nextLine(); 
                    System.out.print("Introduce el mensaje: ");
                    String texto = in.nextLine();
                    contestadora.agregarMensaje(new Mensaje(texto));
                    break;
                case 2:
                    contestadora.escucharMensaje();
                    break;
                case 3:
                    contestadora.escucharMensajes();
                    break;
                case 4:
                    System.out.println("Beep.. Beep...");
                    break;
                default:
                    System.out.println("Opcion invalida");
            }
        } while (opcion != 4);
    }

}
