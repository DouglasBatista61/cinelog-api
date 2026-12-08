package br.com.cinelog.cinelog_api.repository;

import br.com.cinelog.cinelog_api.model.TituloSalvo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CinelogRepository extends JpaRepository<TituloSalvo, Long> {

    List<TituloSalvo> findByTituloContainingIgnoreCase(String titulo);
}
