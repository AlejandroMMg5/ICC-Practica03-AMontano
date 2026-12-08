/**
 * Representa un mensaje de voz (simulado como texto) que puede almacenarse
 * en una contestadora. Cada mensaje guarda su contenido y si ya fue escuchado
 *
 * @author Alejandro Montaño Mauro
 * @version 1.0
 */

public class Mensaje{
    /** Texto del mensaje */
    private String contenido;
    
    /** Indica si el mensaje ya fue escuchado */
    private boolean escuchado;

    // constructores 
    /**
     * Construye un mensaje cuyo contenido es un espacio en blanco
     * y lo marca como no escuchado
     */
    public Mensaje(){
        this.contenido = " ";
        this.escuchado = false;
    }

    /**
     * Construye un mensaje con el contenido especificado
     * y lo marca como no escuchado
     *
     * @param contenido texto del mensaje
     */
    public Mensaje(String contenido) {
        this.contenido = contenido;
        this.escuchado = false;
    }
    // Fin constructores

    // GETERS
     /**
     * Devuelve el contenido del mensaje sin marcarlo como escuchado
     *
     * @return el texto del mensaje
     */
    public String getContenido(){
        return contenido;
    }
    /**
     * Devuelve el estado de escucha del mensaje.
     *
     * @return true  si el mensaje esta marcado como escuchado o false de no ser asi
     */
    public boolean getEscuchado(){
        return escuchado;
    } 

    // SETERS
    /**
     * Reemplaza el contenido del mensaj (No modifica su estado de escucha)
     *
     * @param contenido nuevo texto del mensaje
     */
    public void setContenido(String contenido){
        this.contenido = contenido;
    }
     /**
     * Cambia el estado de escucha del mensaje
     *
     * @param escuchado  para marcarlo como escuchado o no
     *                  
     */
    public void setEscuchado(boolean escuchado){
        this.escuchado = escuchado;
    }

    // METODOS ADICIONALES
    /**
     * Marca el mensaje como escuchado y devuelve su contenido
     *
     * @return el texto del mensaje
     */
    public String escuchar(){
        this.escuchado = true;
        return contenido;
    }
    /**
     * Indica si el mensaje ya fue escuchado
     *
     * @return true si ya fue escuchado; false en caso contrario
     */
    public boolean fueEscuchado(){
        return this.escuchado;
    }

}