package io.github.aplaraujo.business.services;

import io.github.aplaraujo.infrastructure.entities.Usuario;
import io.github.aplaraujo.infrastructure.repositories.UsuarioRepository;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {
    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public void salvarUsuario(Usuario usuario) {
        usuarioRepository.saveAndFlush(usuario); // saveAndFlush: Salva a informação no banco de dados e fecha a conexão
    }

    public Usuario buscarUsuarioPorEmail(String email) {
        return usuarioRepository.findByEmail(email).orElseThrow(() ->  new RuntimeException("E-mail não encontrado!"));
    }

    public void excluirUsuarioPorEmail(String email) {
        usuarioRepository.deleteByEmail(email);
    }

    public void atualizarUsuarioPorId(Long id, Usuario usuario) {
        Usuario entity = usuarioRepository.findById(id).orElseThrow(() ->  new RuntimeException("Usuário não encontrado!"));

        Usuario usuarioAtualizado = Usuario.builder()
                .email(usuario.getEmail() != null ? usuario.getEmail() : entity.getEmail())
                .nome(usuario.getNome() != null ? usuario.getNome() : entity.getNome())
                .id(entity.getId())
                .build();

        usuarioRepository.saveAndFlush(usuarioAtualizado);
    }
}
