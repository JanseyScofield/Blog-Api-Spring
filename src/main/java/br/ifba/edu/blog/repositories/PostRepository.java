package br.ifba.edu.blog.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import br.ifba.edu.blog.entities.Post;

public interface PostRepository extends JpaRepository<Post, Long>{
	List<Post> findByTituloContaining(String titulo);
}
