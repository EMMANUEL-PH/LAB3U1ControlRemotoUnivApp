package Interfaz; // Paquete donde se encuentra la clase principal

import lab3u1controlremotounivapp.DVD;        // Importa la clase DVD
import lab3u1controlremotounivapp.Stereo;     // Importa la clase Stereo
import lab3u1controlremotounivapp.Television; // Importa la clase Television

/**
 *
 * Emmanuel Ponce Humildad
 */
public class LAB3U1ControlRemotoUnivApp  // Clase principal de la aplicación
{

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args)  // Método principal del programa
    {
        ControlRemotoUniversal control = new ControlRemotoUniversal(); // Se crea el control remoto universal

        Television tv = new Television(); // Se crea un objeto Television
        Stereo st = new Stereo();         // Se crea un objeto Stereo
        DVD dvr = new DVD();              // Se crea un objeto DVD (DVR)
        
        control.conectar(tv);        // Conecta el control remoto a la televisión
        control.estado();            // Muestra el estado inicial de la TV
        control.encender();          // Enciende la TV usando el control remoto
        tv.subirCanal();             // Sube el canal directamente desde la TV
        control.encender();          // Intenta encender la TV nuevamente
        control.apagar();            // Apaga la TV
        control.apagar();            // Intenta apagar la TV nuevamente
        control.estado();            // Muestra el estado actual de la TV
        tv.subirCanal();             // Intenta subir el canal con la TV apagada
        control.encender();          // Enciende nuevamente la TV
        control.estado();            // Muestra el estado final de la TV
        
        System.out.print("\n");      // Imprime un salto de línea para separar secciones
        
        control.conectar(st);        // Conecta el control remoto al stereo
        control.estado();            // Muestra el estado inicial del stereo
        control.encender();          // Enciende el stereo
        st.subirVolumen();           // Sube el volumen directamente desde el stereo
        control.encender();          // Intenta encender nuevamente el stereo
        control.apagar();            // Apaga el stereo
        control.apagar();            // Intenta apagar el stereo nuevamente
        control.estado();            // Muestra el estado actual del stereo
        st.subirVolumen();           // Intenta subir el volumen con el stereo apagado
        control.encender();          // Enciende nuevamente el stereo
        control.estado();            // Muestra el estado final del stereo
        
        System.out.print("\n");      // Imprime un salto de línea para separar secciones
        
        control.conectar(dvr);       // Conecta el control remoto al DVR
        control.estado();            // Muestra el estado inicial del DVR
        control.encender();          // Enciende el DVR
        dvr.iniciarGrabacion();      // Inicia la grabación directamente desde el DVR
        control.encender();          // Intenta encender nuevamente el DVR
        control.apagar();            // Apaga el DVR
        control.apagar();            // Intenta apagar el DVR nuevamente
        control.estado();            // Muestra el estado actual del DVR
        dvr.iniciarGrabacion();      // Intenta iniciar grabación con el DVR apagado
        control.encender();          // Enciende nuevamente el DVR
        control.estado();            // Muestra el estado final del DVR
        
    }
    
}
