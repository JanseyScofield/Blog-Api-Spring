package br.ifba.edu.blog.dtos;

import br.ifba.edu.blog.entities.Categoria;
import br.ifba.edu.blog.entities.Post;
import br.ifba.edu.blog.entities.Usuario;

public record PostDTO(Long id, String titulo, String texto, Usuario usuario, Categoria catergoria) {
	public PostDTO(Post post) {
		this(post.getId(), post.getTitulo(), post.getTexto(), post.getUsuario(), post.getCategoria());
	}
}
