package lab3u1controlremotounivapp;
// Paquete donde se encuentra la clase Television

/**
 *
 * Emmanuel Ponce Humildad
 */
public class Television extends Dispositivo
// Clase Television que hereda de la clase abstracta Dispositivo
{
    private int canal;
    // Atributo privado que almacena el canal actual de la televisión

    public Television() 
    // Constructor sin parámetros
    {
        super("Television");
        // Llama al constructor de la superclase Dispositivo
        // y asigna el nombre "Television"

        canal = 2;
        // Inicializa el canal por defecto en 2
    }

    public Television(int canalInicial)
    // Constructor que recibe un canal inicial
    {
        super("Television");
        // Llama al constructor de la superclase con el nombre "Television"

        canal = canalInicial;
        // Asigna el canal inicial recibido al atributo canal
    }
    

    @Override
    public void apagar() 
    // Implementación del método abstracto apagar()
    {
        if(encendido == true)
            // Si la televisión está encendida
            System.out.println("La TV esta apagada");
        else
            // Si la televisión ya estaba apagada
            System.out.println("La TV ha sido apagada");
        
        encendido = false;
        // Cambia el estado del dispositivo a apagado
    }
    

    @Override
    public void encender() 
    // Implementación del método abstracto encender()
    {
        if(encendido == true)
            // Si la televisión ya estaba encendida
            System.out.println("TV ya estaba encendida. Canal actual " + canal);
        else
            // Si la televisión estaba apagada y se enciende
            System.out.println("TV fue encendida. Canal actual " + canal);
        
        encendido = true;
        // Cambia el estado del dispositivo a encendido
        
    }
    
    public void subirCanal()
    // Método propio de la clase Television para aumentar el canal
    {
        if(encendido == false)
            // Si la televisión está apagada
            System.out.println("La TV esta apagada. No se puede cambiar de canal");
        else
            // Si la televisión está encendida
            canal++;
            // Incrementa el canal en una unidad
    }
}
