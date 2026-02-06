package lab3u1controlremotounivapp;
// Paquete donde se encuentra la clase DVD

/**
 *
 * Emmanuel Ponce Humildad
 */
public class DVD extends Dispositivo
// Clase DVD (DVR) que hereda de la clase abstracta Dispositivo
{
    private boolean listoParaGrabar;
    // Indica si el dispositivo está listo para iniciar una grabación

    public DVD() 
    // Constructor sin parámetros
    {
        super("DVR");
        // Llama al constructor de la superclase Dispositivo
        // y asigna el nombre "DVR"

        listoParaGrabar = false;
        // Inicializa el DVR como no listo para grabar
    }

    @Override
    public void encender() 
    // Implementación del método abstracto encender()
    {
        if(encendido == false)
            // Si el DVR estaba apagado
            System.out.println("DVR ha sido encendido");
        else if(encendido == true && listoParaGrabar == false)
            // Si el DVR ya está encendido pero no está grabando
            System.out.println("DVR esta encendido.");
        else if(encendido == true && listoParaGrabar == true)
            // Si el DVR está encendido y actualmente está grabando
            System.out.println("DVR esta encendido. esta grabando");
            
        encendido = true;
        // Cambia el estado del dispositivo a encendido
    }

    @Override
    public void apagar() 
    // Implementación del método abstracto apagar()
    {
        if(encendido == true)
            // Si el DVR está encendido
            System.out.println("DVR ha sido apagado");
        else
            // Si el DVR ya estaba apagado
            System.out.println("DVR esta apagado");

        encendido = false;
        // Cambia el estado del dispositivo a apagado
    }
    
    public void iniciarGrabacion()
    // Método propio de la clase DVD/DVR para iniciar una grabación
    {
        if(encendido == true)
        {
            // Si el DVR está encendido
            listoParaGrabar = true;
            // Marca el DVR como listo para grabar

            System.out.println("El DVR ha iniciado la grabacion");
        }
        else 
            // Si el DVR está apagado
            System.out.println("El DVR esta apagado no se puede iniciar grabacion");
    }
    
}
