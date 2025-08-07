package com.LojaCelulares.Celular.Controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.LojaCelulares.Celular.Models.CelularModel;
import com.LojaCelulares.Celular.Repositories.ICelular;

@RestController
@RequestMapping("/celular")
public class CelularController {
	
	@Autowired
	private ICelular repository;
	
	@GetMapping("/teste")
	public String teste() {
		return "Servidor rodando!!!";
	}
	@GetMapping()
	public List<CelularModel> lista(){
		return (List<CelularModel>)repository.findAll();
	}
	
	@PostMapping()
	public CelularModel inserir(@RequestBody CelularModel dao ) {
		CelularModel novoCelular = repository.save(dao);
		return novoCelular;
	}
	@PutMapping()
	public CelularModel atualizar(@RequestBody CelularModel dao ) {
		CelularModel novoCelular = repository.save(dao);
		return novoCelular;
	}
	@DeleteMapping("/{id}")
	public String deleta(@PathVariable Integer id) {
		Optional<CelularModel>dao = repository.findById(id);
		if(dao.isPresent()) {
			repository.deleteById(id);
			return "Celular com id: " + id + " deletado com sucesso!!!";
		}else {
			return "Celular com id: " + id + " não encontrado";
		}
		
	}

}
