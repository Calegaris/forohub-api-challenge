// Repositorio para Usuario
package com.alura.forohub.usuario.repositorio;
import com.alura.forohub.usuario.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {}