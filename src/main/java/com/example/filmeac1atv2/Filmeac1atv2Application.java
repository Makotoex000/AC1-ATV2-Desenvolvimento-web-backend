package com.example.filmeac1atv2;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.filmeac1atv2.models.Diretor;
import com.example.filmeac1atv2.models.Filme;
import com.example.filmeac1atv2.repository.DiretorRepository;
import com.example.filmeac1atv2.repository.FilmeRepository;

@SpringBootApplication
public class Filmeac1atv2Application {
	@Bean
	public CommandLineRunner init(
		@Autowired 	FilmeRepository filmeRepository,
		@Autowired DiretorRepository diretorRepository){
			return args ->{
				Diretor d1 = new Diretor(null, "Ronald", null);
				d1 = diretorRepository.save(d1);
				
				Diretor d2 = new Diretor(null, "Dalva", null);
				d2 = diretorRepository.save(d2);

				Filme f1 = new Filme(null, "Homem Aranha", 90, d1);
				f1 = filmeRepository.save(f1);

				Filme f2 = new Filme(null, "BATMAN", 180, d2);
				f2 = filmeRepository.save(f2);

				Filme f3 = new Filme(null, "Homem de Ferro", 120, d1);
				f3 = filmeRepository.save(f3);

				System.out.println("*** 	DURAÇÃO MAIOR QUE 60 ***");	
				List<Filme> resutadoMaior = filmeRepository.findByDuracaoGreaterThan(60);
				resutadoMaior.forEach(f -> System.out.println(f.getTitulo() +  " - " + f.getDuracao()));

				System.out.println("*** DURAÇÃO MENOR OU IGUAL A 120 ***");
				List<Filme> resultadoMenorIgual = filmeRepository.findByDuracaoLessThanEqual(120);
				resultadoMenorIgual.forEach(f -> System.out.println(f.getTitulo() + " - " + f.getDuracao()));

				System.out.println("*** TITULOS QUE COMEÇAM COM H ***");
				List<Filme> resultadoLetra = filmeRepository.findByTituloStartingWith("H");
				resultadoLetra.forEach(f -> System.out.println(f.getTitulo() + " - " + f.getDuracao()));

				System.out.println("*** DIRETOR COM R ***");
				List<Diretor> resultadoDirLetra = diretorRepository.findByNomeStartingWith("R");
				resultadoDirLetra.forEach(d -> System.out.println(d.getNome()));

				System.out.println("*** DIRETOR POR ID ***");
				Diretor resultadoDiretorId = diretorRepository.findDiretorFetchFilmes(d1.getId());
				System.out.println(resultadoDiretorId.getNome() + " tem " + resultadoDiretorId.getFilmes());
			};
		}

	public static void main(String[] args) {
		SpringApplication.run(Filmeac1atv2Application.class, args);
	}

}
