package com.focus.focus_api.Dto;

public class LoginRequest {
    private String usuarioOrCorreo;
    private String contraseña;

    public String getUsuarioOrCorreo() {
        return usuarioOrCorreo;
    }

    public void setUsernameOrEmail(String usuarioorCorreo) {
        this.usuarioOrCorreo = usuarioorCorreo;
    }

    public String getContraseña() {
        return contraseña;
    }

    public void set(String contraseña) {
        this.contraseña = contraseña;
    }
}
