package com.focus.focus_api.Service;

import com.focus.focus_api.Dto.LoginRequest;
import com.focus.focus_api.Dto.LoginResponse;
import com.focus.focus_api.Dto.PasswordChangeRequest; // Asegúrate de crear este DTO

public interface UsuarioService {

  /**
   * Authenticates a user based on the provided login request.
   *
   * @param request the login request containing user credentials
   * @return a LoginResponse containing authentication results
   */
  LoginResponse login(LoginRequest request);

  /**
   * Checks if a user with the given username exists.
   *
   * @param usuario the username to check
   * @return true if the user exists, false otherwise
   */
  boolean existsByUsuario(String usuario);

  /**
   * Checks if a user with the given email exists.
   *
   * @param correo the email to check
   * @return true if the email exists, false otherwise
   */
  boolean existsByCorreo(String correo);

  /**
   * Changes the password for the user with the given email.
   *
   * @param request the request containing the email and new password
   * @return true if the password was changed successfully, false otherwise
   */
  boolean changePassword(PasswordChangeRequest request);

  /**
   * Sends a password reset code to the user's email.
   *
   * @param correo the email to send the reset code to
   * @return true if the email was sent successfully, false otherwise
   */
  boolean sendResetCode(String correo);
}
