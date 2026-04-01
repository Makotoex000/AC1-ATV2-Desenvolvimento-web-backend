package com.example.filmeac1atv2.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.filmeac1atv2.models.Diretor;

public interface DiretorRepository extends JpaRepository<Diretor, Long> {

    List<Diretor> findByNomeStartingWith(String nome);

    @Query("select d from Diretor d left join fetch d.filmes where d.id = :id")
    Diretor findDiretorFetchFilmes(@Param("id")Long id);

    
}
