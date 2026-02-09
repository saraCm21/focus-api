package com.focus.focus_api.Controller;

import com.focus.focus_api.Dto.LoginRequest;
import com.focus.focus_api.Dto.LoginResponse;
import com.focus.focus_api.Dto.PasswordChangeRequest;
import com.focus.focus_api.Dto.SendEmailRequest;
import com.focus.focus_api.Service.UsuarioService;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
        LoginResponse response = usuarioService.login(request);

        if (response.isSuccess()) {
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
        }
    }

    @PostMapping("/send-email")
    public ResponseEntity<Map<String, Object>> sendEmail(@RequestBody SendEmailRequest request) {
        boolean enviado = usuarioService.sendResetCode(request.getCorreo());
        Map<String, Object> response = new HashMap<>();

        if (enviado) {
            response.put("success", true);
            response.put("message", "Código enviado al correo");
            return ResponseEntity.ok(response);
        } else {
            response.put("success", false);
            response.put("message", "Correo no registrado");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }


    @PostMapping("/reset-password")
    public ResponseEntity<Map<String, Object>> resetPassword(@RequestBody PasswordChangeRequest request) {
        Map<String, Object> response = new HashMap<>();
        try {
            boolean cambiado = usuarioService.changePassword(request);

            if (cambiado) {
                response.put("success", true);
                response.put("message", "Contraseña cambiada correctamente");
                return ResponseEntity.ok(response);
            } else {
                response.put("success", false);
                response.put("message", "Error al restablecer contraseña. Código o correo inválido.");
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
            }

        } catch (Exception e) {
            e.printStackTrace(); // Muestra en consola el error exacto
            response.put("success", false);
            response.put("message", "Error interno del servidor: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

}
