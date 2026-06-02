/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package handler;

/**
 *
 * @author Anna
 */
public class MinimoOitoHandler extends Handler{
    
    @Override
    public boolean validar(String login, String senha) {
        if (senha.length() < 8) {
            System.out.println("A senha deve possuir no mi­nimo 8 caracteres.");
            return false;
        }

        return proximo == null || proximo.validar(login, senha);
    }
}