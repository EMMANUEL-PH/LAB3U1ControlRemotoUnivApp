package Interfaz;
// Paquete donde se encuentra la clase ControlRemotoUniversal

import lab3u1controlremotounivapp.Dispositivo;
// Importa la clase abstracta Dispositivo para trabajar con ella
// sin depender de clases concretas como Television, Stereo o DVD

/**
 *
 * Emmanuel Ponce Humildad
 */
public class ControlRemotoUniversal 
// Clase que representa un control remoto universal
// Se comunica únicamente con la abstracción Dispositivo
{
    private Dispositivo dispositivoActual;
    // Atributo que almacena el dispositivo actualmente conectado al control

    // Conecta un dispositivo
    public void conectar(Dispositivo d) 
    {
        this.dispositivoActual = d;
        // Asigna el dispositivo recibido como el dispositivo actual

        System.out.println("Control Remoto Universal conectado a: " + d.getNombre());
        // Muestra el nombre del dispositivo conectado usando un método
        // de la clase abstracta Dispositivo
    }

    public void encender() 
    // Método para encender el dispositivo conectado
    {
        if (dispositivoActual == null) {
            // Verifica que exista un dispositivo conectado
            System.out.println("No hay dispositivo conectado");
            return;
        }
        dispositivoActual.encender();
        // Llama al método encender() del dispositivo real (polimorfismo)
    }

    public void apagar() 
    // Método para apagar el dispositivo conectado
    {
        if (dispositivoActual == null) {
            // Verifica que exista un dispositivo conectado
            System.out.println("No hay dispositivo conectado");
            return;
        }
        dispositivoActual.apagar();
        // Llama al método apagar() del dispositivo real
    }

    public void estado() 
    // Método que muestra el estado del dispositivo conectado
    {
        if (dispositivoActual == null) {
            // Verifica que exista un dispositivo conectado
            System.out.println("No hay dispositivo conectado");
            return;
        }

        String estado = dispositivoActual.isEncendido()
                ? "Encendido"
                : "Apagado";
        // Usa el método isEncendido() de Dispositivo para determinar el estado

        System.out.println(
            "Estado de " + dispositivoActual.getNombre() + ": " + estado
        );
        // Muestra el nombre y el estado del dispositivo conectado
    }
}
