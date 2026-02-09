package com.focus.focus_api.Service.Implment;

import com.focus.focus_api.Dto.LoginRequest;
import com.focus.focus_api.Dto.LoginResponse;
import com.focus.focus_api.Model.Usuario;
import com.focus.focus_api.Repository.UsuarioRepository;
import com.focus.focus_api.Service.UsuarioService;
import com.focus.focus_api.Utils.JwtUtil;
import com.focus.focus_api.Dto.PasswordChangeRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
// import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;

@Service
public class UsuarioServiceImpl implements UsuarioService {
    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private JavaMailSender mailSender;

    // private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();


    @Override
    public LoginResponse login(LoginRequest request) {
        Optional<Usuario> usuarioOpt = usuarioRepository.findByUsuario(request.getUsuarioOrCorreo());

        // Si no encuentra por usuario, busca por correo
        if (usuarioOpt.isEmpty()) {
            usuarioOpt = usuarioRepository.findByCorreo(request.getUsuarioOrCorreo());
        }

        if (usuarioOpt.isEmpty()) {
            return new LoginResponse("Usuario o correo no registrado", false, null);
        }

        Usuario usuario = usuarioOpt.get();

        // Verificar contraseña
        if (!usuario.getContrasena().equals(request.getContraseña())) {
            return new LoginResponse("Contraseña incorrecta", false, null);
        }

        String token = JwtUtil.generateToken(usuario.getCorreo());

        return new LoginResponse("Inicio de sesión exitoso", true, token);

        // Verificar la contraseña
        //if (!passwordEncoder.matches(request.getContraseña(), usuario.getContrasena())) {
        //    return new LoginResponse("Contraseña incorrecta", false);
        //}

    }

    @Override
    public boolean existsByUsuario(String usuario) {
        return usuarioRepository.findByUsuario(usuario).isPresent();
    }

    @Override
    public boolean existsByCorreo(String correo) {
        return usuarioRepository.findByCorreo(correo).isPresent();
    }

    // Método para enviar el código de restablecimiento de contraseña
    @Override
    public boolean sendResetCode(String correo) {
        Optional<Usuario> usuarioOpt = usuarioRepository.findByCorreo(correo);
        if (usuarioOpt.isEmpty()) {
            return false;
        }

        Usuario usuario = usuarioOpt.get();

        int codigo = new Random().nextInt(900000) + 100000;
        usuario.setCodigo(codigo);
        usuario.setTime_limit(LocalDateTime.now().plusMinutes(15));
        usuarioRepository.save(usuario);

        try {
            SimpleMailMessage mensaje = new SimpleMailMessage();
            mensaje.setFrom("sasacm0610@gmail.com");
            mensaje.setTo(usuario.getCorreo());
            mensaje.setSubject("Código de recuperación");
            mensaje.setText("Tu código de recuperación es: " + codigo + ". Tiene validez de 15 minutos.");
            mailSender.send(mensaje);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }


    // Método para verificar el código y cambiar la contraseña
    @Override
    public boolean changePassword(PasswordChangeRequest request) {
        Usuario usuario = usuarioRepository.findByCorreo(request.getCorreo()).orElse(null);
        if (usuario == null)
            return false;

        // Verifica código y tiempo límite
        if (usuario.getCodigo() == null || usuario.getTime_limit() == null)
            return false;
        if (!usuario.getCodigo().equals(request.getCodigo()))
            return false;
        if (usuario.getTime_limit().isBefore(LocalDateTime.now()))
            return false;

        // Cambia la contraseña y limpia el código de recuperación
        usuario.setContrasena(request.getNuevaContraseña());
        usuario.setCodigo(null);
        usuario.setTime_limit(null);
        usuarioRepository.save(usuario);
        return true;
    }
   
}
