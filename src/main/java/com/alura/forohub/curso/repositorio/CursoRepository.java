// Repositorio para Curso
package com.alura.forohub.curso.repositorio;
import com.alura.forohub.curso.Curso;
import org.springframework.data.jpa.repository.JpaRepository;
public interface CursoRepository extends JpaRepository<Curso, Long> {}