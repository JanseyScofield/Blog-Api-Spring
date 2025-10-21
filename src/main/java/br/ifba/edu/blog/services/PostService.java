package br.ifba.edu.blog.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import br.ifba.edu.blog.dtos.PostDTO;
import br.ifba.edu.blog.dtos.PostFormDTO;
import br.ifba.edu.blog.entities.Post;
import br.ifba.edu.blog.entities.Usuario;
import br.ifba.edu.blog.repositories.PostRepository;
import br.ifba.edu.blog.repositories.UsuarioRepository;

@Service
public class PostService {
	private PostRepository postRepository;
	private UsuarioRepository usuarioRepository;
	
	public PostService(PostRepository postRepository, UsuarioRepository usuarioRepository) {
		this.postRepository = postRepository;
		this.usuarioRepository = usuarioRepository;
	}
	
	public List<PostDTO> getAllPosts() {
		return this.postRepository
				.findAll()
				.stream()
				.map(PostDTO::new)
				.toList();
	}
	
	public PostDTO getPostById(Long id) {
		Post post = getPostModelById(id);
		return post == null? new PostDTO(post) : null;
	}	
	
	public List<PostDTO> getPostByTitulo(String titulo){
		List<PostDTO> posts = this.postRepository.findByTituloContaining(titulo)
							.stream()
							.map(PostDTO::new)
							.toList();
		return posts.size() == 0 ? null : posts;
	}
	
	public PostDTO criarPost(PostFormDTO form){
		Usuario usuario = this.getUsuarioModelById(form.usuarioId());
		if(usuario == null) {
			return null;
		}
		
		Post newPost = new Post(form.titulo(), form.texto(), usuario, form.catergoria());
		return new PostDTO(this.postRepository.save(newPost));
	}
	
	public PostDTO atualizarPost(PostFormDTO form, Long id) {
		Post oldPost = this.getPostModelById(id);
		if(oldPost == null) {
			return null;
		}
		
		Usuario usuario = this.getUsuarioModelById(form.usuarioId());
		if(usuario == null) {
			return null;
		}
		
		oldPost.setTitulo(form.titulo());
		oldPost.setTexto(form.texto());
		oldPost.setUsuario(usuario);
		oldPost.setCategoria(form.catergoria());
		return new PostDTO(this.postRepository.save(oldPost));
	}
	
	public PostDTO deletePost(Long id) {
		Post post = this.getPostModelById(id);
		if(post == null) {
			return null;
		}
		this.postRepository.delete(post);
		return new PostDTO(post);
	}
	
	private Post getPostModelById(Long id) {
		Optional<Post> postOptional = this.postRepository.findById(id);
		return postOptional.isPresent() ? postOptional.get() : null;
	}
	
	private Usuario getUsuarioModelById(Long id) {
		Optional<Usuario> usuarioOptional = this.usuarioRepository.findById(id);
		return usuarioOptional.isPresent() ? usuarioOptional.get() : null;
	}
	
}
