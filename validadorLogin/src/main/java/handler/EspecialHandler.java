/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package handler;

/**
 *
 * @author Anna
 */
public class EspecialHandler extends Handler{
    
    @Override
    public boolean validar(String login, String senha) {
        if (!senha.matches(".*[@#$%&*].*")) {
            System.out.println("A senha deve possuir pelo menos um caractere especial.");
            return false;
        }

        return proximo == null || proximo.validar(login, senha);
    }
}