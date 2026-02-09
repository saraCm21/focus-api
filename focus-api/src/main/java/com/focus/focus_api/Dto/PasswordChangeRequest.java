package com.focus.focus_api.Dto;

public class PasswordChangeRequest {
    private String correo;
    private int codigo;
    private String nuevaContraseña;

    public PasswordChangeRequest() {
    }

    public PasswordChangeRequest(String correo, int codigo, String nuevaContraseña) {
        this.correo = correo;
        this.codigo = codigo;
        this.nuevaContraseña = nuevaContraseña;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNuevaContraseña() {
        return nuevaContraseña;
    }

    public void setNuevaContrasena(String nuevaContraseña) {
        this.nuevaContraseña = nuevaContraseña;
    }

}
