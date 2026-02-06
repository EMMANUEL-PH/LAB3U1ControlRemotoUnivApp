package lab3u1controlremotounivapp; 
// Define el paquete donde se encuentra la clase

/**
 *
 * Emmanuel Ponce Humildad
 */
public abstract class Dispositivo 
// Clase abstracta que sirve como clase base para otros dispositivos
{
    protected boolean encendido;
    // Atributo que indica si el dispositivo está encendido o apagado
    // protected permite que las subclases accedan directamente a este campo

    private String nombre;
    // Nombre del dispositivo (solo accesible dentro de esta clase)

    public Dispositivo(String nombre) 
    // Constructor que recibe el nombre del dispositivo
    {
        this.nombre = nombre;
        // Asigna el nombre recibido al atributo nombre

        encendido = false;
        // Inicializa el dispositivo como apagado al crearse
    }
    
    public abstract void encender();
    // Método abstracto que obliga a las subclases a definir
    // cómo se enciende el dispositivo
    
    public abstract void apagar();
    // Método abstracto que obliga a las subclases a definir
    // cómo se apaga el dispositivo

    /**
     * @return the encendido
     */
    public boolean isEncendido() 
    // Método getter que devuelve el estado del dispositivo
    {
        return encendido;
        // Retorna true si está encendido, false si está apagado
    }

    /**
     * @return the nombre
     */
    public String getNombre() 
    // Método getter que devuelve el nombre del dispositivo
    {
        return nombre;
        // Retorna el nombre del dispositivo
    }
    
}
