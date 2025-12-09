
package mx.itson.cineappbd.app;

// @author Andrey

import mx.itson.cineappbd.vistas.MenuPrincipalGUI;


public class App 
{
    
    public static void main(String[] args) {

        // para segurar que la GUI se inicie en el hilo correcto
        javax.swing.SwingUtilities.invokeLater(() -> {

            MenuPrincipalGUI menu = new MenuPrincipalGUI();
            menu.setVisible(true);

        });
    }
    
}
