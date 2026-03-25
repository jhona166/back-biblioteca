package org.example.dto;

public class RestablecerContraseniaRequest {

    private String token;
    private String nuevaContrasenia;

    public RestablecerContraseniaRequest() {
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getNuevaContrasenia() {
        return nuevaContrasenia;
    }

    public void setNuevaContrasenia(String nuevaContrasenia) {
        this.nuevaContrasenia = nuevaContrasenia;
    }
}