// src/main/java/vallegrade/edu/pe/AppLauncher.java
package vallegrade.edu.pe;

import vallegrade.edu.pe.view.LoginView;
import javax.swing.SwingUtilities;

public class AppLauncher {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            System.out.println("🚀 Iniciando aplicación...");
            new LoginView();
        });
    }
}