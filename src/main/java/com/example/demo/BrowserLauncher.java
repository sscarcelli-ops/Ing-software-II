package com.example.demo;
import java.awt.Desktop;
import java.awt.GraphicsEnvironment;
import java.net.URI;

public class BrowserLauncher implements Runnable {
    @Override
    public void run() {
        try {
            if (!GraphicsEnvironment.isHeadless() && Desktop.isDesktopSupported()) {
                Desktop.getDesktop().browse(new URI("http://localhost:8080"));
            } else {
                System.out.println("Entorno sin GUI: no se puede abrir el navegador automáticamente.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
