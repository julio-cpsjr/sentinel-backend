package br.com.sentinel.service;


import br.com.sentinel.dto.LoginRequest;
import br.com.sentinel.dto.RegisterRequest;
import br.com.sentinel.model.AuthLogin;
import br.com.sentinel.repository.AuthRepository;
import br.com.sentinel.repository.UserRepository;
import br.com.sentinel.model.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final AuthRepository repository;
    private final PasswordEncoder encoder;
    private final JwtService jwtService;

    public AuthService(AuthRepository repository,
                       PasswordEncoder encoder,
                       JwtService jwtService) {
        this.repository = repository;
        this.encoder = encoder;
        this.jwtService = jwtService;
    }

    public String register(RegisterRequest request) {

        AuthLogin user = new AuthLogin();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(
                encoder.encode(request.getPassword())
        );

        repository.save(user);

        return "Usuário cadastrado";
    }

    public String login(LoginRequest request) {

        AuthLogin user = (AuthLogin) repository.findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new RuntimeException("Usuário não encontrado"));

        if (!encoder.matches(
                request.getPassword(),
                user.getPassword())) {

            throw new RuntimeException("Senha inválida");
        }

        return jwtService.generateToken(user.getEmail());
    }
}

