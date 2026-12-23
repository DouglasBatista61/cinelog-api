package br.com.cinelog.cinelog_api.service;

import br.com.cinelog.cinelog_api.dto.AtualizarTituloDTO;
import br.com.cinelog.cinelog_api.dto.TituloSalvoDTO;
import br.com.cinelog.cinelog_api.exception.TituloNaoEncontradoException;
import br.com.cinelog.cinelog_api.model.Status;
import br.com.cinelog.cinelog_api.model.TituloSalvo;
import br.com.cinelog.cinelog_api.repository.CinelogRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CinelogService {

    private final CinelogRepository cinelogRepository;

    public CinelogService(CinelogRepository cinelogRepository) {
        this.cinelogRepository = cinelogRepository;
    }

    public TituloSalvoDTO adicionarTitulo(TituloSalvoDTO tituloSalvoDTO) {
        TituloSalvo tituloSalvo = toEntity(tituloSalvoDTO);
        if(tituloSalvo.getAssistidoEm() != null){
            tituloSalvo.setStatus(Status.ASSISTIDO);
        }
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

    public TituloSalvoDTO buscarPorId(Long id) {
        TituloSalvo tituloSalvo = cinelogRepository.findById(id)
                .orElseThrow(() -> new TituloNaoEncontradoException(id));
        return toDto(tituloSalvo);
    }

    public TituloSalvoDTO atualizarTitulo(Long id, AtualizarTituloDTO atualizarTituloDTO) {
        TituloSalvo tituloSalvo = cinelogRepository.findById(id)
                .orElseThrow(() -> new TituloNaoEncontradoException(id));

        if (atualizarTituloDTO.getStatus() != null) {
            tituloSalvo.setStatus(atualizarTituloDTO.getStatus());
        }
        if (atualizarTituloDTO.getAssistidoEm() != null) {
            tituloSalvo.setAssistidoEm(atualizarTituloDTO.getAssistidoEm());
            tituloSalvo.setStatus(Status.ASSISTIDO);
        }
        if (atualizarTituloDTO.getNotaPessoal() != null) {
            tituloSalvo.setNotaPessoal(atualizarTituloDTO.getNotaPessoal());
        }
        if (atualizarTituloDTO.getComentario() != null) {
            tituloSalvo.setComentario(atualizarTituloDTO.getComentario());
        }

        return toDto(cinelogRepository.save(tituloSalvo));
    }

    public void deletarTitulo(Long id) {
        if (!cinelogRepository.existsById(id)) {
            throw new TituloNaoEncontradoException(id);
        }
        cinelogRepository.deleteById(id);
    }

    private TituloSalvoDTO toDto(TituloSalvo tituloSalvo) {
        return new TituloSalvoDTO(tituloSalvo.getId(), tituloSalvo.getTmdbId(), tituloSalvo.getTitulo(),
                tituloSalvo.getTipo(), tituloSalvo.getAno(), tituloSalvo.getNotaPessoal(), tituloSalvo.getComentario(),
                tituloSalvo.getCriadoEm(), tituloSalvo.getAssistidoEm(), tituloSalvo.getStatus());

    }

    private TituloSalvo toEntity(TituloSalvoDTO tituloSalvoDTO) {
        return new TituloSalvo(tituloSalvoDTO.getTmdbId(), tituloSalvoDTO.getTitulo(), tituloSalvoDTO.getTipo(),
                tituloSalvoDTO.getAno(), tituloSalvoDTO.getNotaPessoal(), tituloSalvoDTO.getComentario(),
                tituloSalvoDTO.getCriadoEm(), tituloSalvoDTO.getAssistidoEm(), tituloSalvoDTO.getStatus());
    }
}
