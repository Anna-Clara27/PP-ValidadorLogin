/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package handler;

/**
 *
 * @author Anna
 */
public abstract class Handler {
    
    protected Handler proximo;

    public void setProximo(Handler proximo) {
        this.proximo = proximo;
    }

    public abstract boolean validar(String login, String senha);
}