package com.focus.focus_api;

import com.focus.focus_api.Repository.UsuarioRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class FocusApiApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(FocusApiApplication.class, args);
	}

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Override
    public void run(String... args) throws Exception {
        System.out.println(usuarioRepository.findByUsuario("saracm"));
    }

}
