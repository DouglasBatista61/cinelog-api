package br.com.cinelog.cinelog_api.service;

import br.com.cinelog.cinelog_api.dto.TituloSalvoDTO;
import br.com.cinelog.cinelog_api.model.TituloSalvo;
import br.com.cinelog.cinelog_api.repository.CinelogRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CinelogService {

    private final CinelogRepository cinelogRepository;

    public CinelogService(CinelogRepository cinelogRepository) {
        this.cinelogRepository = cinelogRepository;
    }

    public TituloSalvoDTO adicionarTitulo(TituloSalvoDTO tituloSalvoDTO) {
        TituloSalvo tituloSalvo = toEntity(tituloSalvoDTO);
        return toDto(cinelogRepository.save(tituloSalvo));
    }

    public List<TituloSalvoDTO> buscarTitulos(String titulo) {
        List<TituloSalvo> tituloSalvos;
        if (titulo == null) {
            tituloSalvos = cinelogRepository.findAll();
        } else {
            tituloSalvos = cinelogRepository.findByTituloContainingIgnoreCase(titulo);
        }
        return tituloSalvos.stream()
                .map(titulos -> toDto(titulos))
                .toList();
    }

    private TituloSalvoDTO toDto(TituloSalvo tituloSalvo) {
        return new TituloSalvoDTO(tituloSalvo.getId(), tituloSalvo.getTmdbId(), tituloSalvo.getTitulo(),
                tituloSalvo.getTipo(), tituloSalvo.getAno(), tituloSalvo.getStatus());

    }

    private TituloSalvo toEntity(TituloSalvoDTO tituloSalvoDTO) {
        return new TituloSalvo(tituloSalvoDTO.getTmdbId(), tituloSalvoDTO.getTitulo(), tituloSalvoDTO.getTipo(),
                tituloSalvoDTO.getAno(), tituloSalvoDTO.getStatus());
    }
}
