package br.com.banco;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.awt.Desktop;
import java.net.URI;

@SpringBootApplication
public class BancoApplication {

    public static void main(String[] args) {
        SpringApplication.run(BancoApplication.class, args);

        String url = "http://localhost:8080";

        // Mensagem no terminal
        System.out.println("==============================================");
        System.out.println(" 🚀 Servidor rodando na porta 8080!");
        System.out.println(" 👉 Acesse: " + url);
        System.out.println("==============================================");

        // tentar abrir automaticamente o navegador
        try {
            if (Desktop.isDesktopSupported()) {
                Desktop.getDesktop().browse(new URI(url));
            }
        } catch (Exception e) {
            System.out.println(" ⚠ Não foi possível abrir o navegador automaticamente.");
        }
    }
}

