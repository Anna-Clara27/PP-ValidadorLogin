/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package handler;

/**
 *
 * @author Anna
 */
public class MaximoDezesseisHandler extends Handler{
    
    @Override
    public boolean validar(String login, String senha) {
        if (senha.length() > 16) {
            System.out.println("A senha deve possuir no maximo 16 caracteres.");
            return false;
        }

        return proximo == null || proximo.validar(login, senha);
    }
}