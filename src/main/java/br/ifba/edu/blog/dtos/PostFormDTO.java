package br.ifba.edu.blog.dtos;

import br.ifba.edu.blog.entities.Categoria;
import br.ifba.edu.blog.entities.Post;
import br.ifba.edu.blog.entities.Usuario;
import jakarta.validation.constraints.NotBlank;

public record PostFormDTO(
		@NotBlank(message = "O título do post não pode ser nulo ou vazio.")
		String titulo,
		@NotBlank(message = "O texto do post não pode ser nulo ou vazio.")
		String texto,
		@NotBlank(message = "O usuário do post não pode ser nulo ou vazio.")
		Long usuarioId,
		@NotBlank(message = "A categoria do post não pode ser nula ou vazia.")
		Categoria catergoria) {
	public PostFormDTO(Post post) {
		this(post.getTitulo(), post.getTexto(), post.getUsuario().getId(), post.getCategoria());
	}
}
