/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package app;

/**
 *
 * @author Anna
 */
import handler.*;
import java.util.Scanner;

public class ValidadorLogin {

    public static void main(String[] args) {
       
       Scanner sc = new Scanner(System.in);

        System.out.print("Login: ");
        String login = sc.nextLine();

        System.out.print("Senha: ");
        String senha = sc.nextLine();

        Handler loginHandler = new LoginHandler();
        Handler maiuscula = new MaiusculaHandler();
        Handler minuscula = new MinusculaHandler();
        Handler especial = new EspecialHandler();
        Handler numero = new NumeroHandler();
        Handler consecutivos = new SemTresConsecutivosHandler();
        Handler minimo = new MinimoOitoHandler();
        Handler maximo = new MaximoDezesseisHandler();

        loginHandler.setProximo(maiuscula);
        maiuscula.setProximo(minuscula);
        minuscula.setProximo(especial);
        especial.setProximo(numero);
        numero.setProximo(consecutivos);
        consecutivos.setProximo(minimo);
        minimo.setProximo(maximo);

        boolean valido = loginHandler.validar(login, senha);

        if (valido) {
            System.out.println("Login e senha validos.");
        } else {
            System.out.println("Validacao falhou.");
        }

        sc.close();
    }
}