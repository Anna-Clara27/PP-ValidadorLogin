/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package handler;

/**
 *
 * @author Anna
 */

import java.util.Arrays;
import java.util.List;

public class LoginHandler extends Handler{
    
     private final List<String> logins = Arrays.asList(
            "admin",
            "usuario",
            "cliente"
    );

    @Override
    public boolean validar(String login, String senha) {
        if (!logins.contains(login)) {
            System.out.println("Login nao cadastrado.");
            return false;
        }

        return proximo == null || proximo.validar(login, senha);
    }
}