package lab3u1controlremotounivapp;
// Paquete donde se encuentra la clase Stereo

/**
 *
 * Emmanuel Ponce Humildad
 */
public class Stereo extends Dispositivo
// Clase Stereo que hereda de la clase abstracta Dispositivo
{
    private int volumen;
    // Atributo privado que representa el volumen actual del stereo

    public Stereo() 
    // Constructor sin parámetros
    {
        super("Stereo");
        // Llama al constructor de la superclase Dispositivo
        // y asigna el nombre "Stereo"

        volumen = 6;
        // Inicializa el volumen por defecto en 6
    }

    @Override
    public void encender() 
    // Implementación del método abstracto encender()
    {
        if(encendido == false)
            // Si el stereo está apagado
            System.out.println("El Stereo ha sido encendido, su volumen este en: " + volumen);
        else
            // Si el stereo ya estaba encendido
            System.out.println("El Stereo ya esta encendido");

        encendido = true;
        // Cambia el estado del dispositivo a encendido
    }

    @Override
    public void apagar() 
    // Implementación del método abstracto apagar()
    {
        if(encendido == true)
            // Si el stereo está encendido
            System.out.println("Esta ha sido apagado");
        else
            // Si el stereo ya estaba apagado
            System.out.println("El Stereo ya esta apagado");

        encendido = false;
        // Cambia el estado del dispositivo a apagado
    }
    
    public void subirVolumen()
    // Método propio de la clase Stereo para aumentar el volumen
    {
        if(encendido == false)
            // Si el stereo está apagado
            System.out.println("El stereo esta apagado. No se puede subir el volumen");
        else
        {
            // Si el stereo está encendido
            System.out.println("Se subio el volumen del Stereo a: " + volumen);
            volumen++;
            // Incrementa el volumen en una unidad
        }
            
    }
    
}
