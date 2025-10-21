package br.ifba.edu.blog.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.ifba.edu.blog.dtos.PostDTO;
import br.ifba.edu.blog.dtos.PostFormDTO;
import br.ifba.edu.blog.services.PostService;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/posts")
public class PostController {
	private PostService postService;
	
	public PostController(PostService postService) {
		this.postService = postService;
	}
	
	@GetMapping
	public List<PostDTO> getAllPosts(){
		return this.postService.getAllPosts();
	}
	
	@GetMapping("/byTitulo/{titulo}")
	public ResponseEntity<List<PostDTO>> getPostsByTitulo(@PathVariable String titulo){
		List<PostDTO> posts = this.postService.getPostByTitulo(titulo);
		if(posts == null) {
			return ResponseEntity.noContent().build();
		}
		return ResponseEntity.ok(posts);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<PostDTO> getPostsById(@PathVariable Long id){
		PostDTO post = this.postService.getPostById(id);
		if(post == null) {
			return ResponseEntity.noContent().build();
		}
		return ResponseEntity.ok(post);
	}
	
	@PostMapping
	@Transactional
	public ResponseEntity<PostDTO> criarPost(@RequestBody @Valid PostFormDTO form){
		return ResponseEntity.status(201).body(this.postService.criarPost(form));
	}
	
	@PutMapping("/{id}")
	@Transactional
	public ResponseEntity<PostDTO> atualizarPost(@RequestBody @Valid PostFormDTO form, @PathVariable Long id){
		PostDTO post = this.postService.atualizarPost(form, id);
		if(post == null) {
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(post);
	}
	
	
	@DeleteMapping("/{id}")
	@Transactional
	public ResponseEntity<PostDTO> deletarPost(@PathVariable Long id) {
		PostDTO post = this.postService.deletePost(id);
		if(post == null) {
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(post);
	}
	
}
