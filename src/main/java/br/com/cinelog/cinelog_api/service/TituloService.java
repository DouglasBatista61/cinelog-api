package br.com.cinelog.cinelog_api.service;

import br.com.cinelog.cinelog_api.dto.AtualizarTituloDTO;
import br.com.cinelog.cinelog_api.dto.TituloSalvoDTO;
import br.com.cinelog.cinelog_api.exception.TituloNaoEncontradoException;
import br.com.cinelog.cinelog_api.model.Status;
import br.com.cinelog.cinelog_api.model.TituloSalvo;
import br.com.cinelog.cinelog_api.repository.TituloRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TituloService {

    private final TituloRepository tituloRepository;

    public TituloService(TituloRepository tituloRepository) {
        this.tituloRepository = tituloRepository;
    }

    public TituloSalvoDTO adicionarTitulo(TituloSalvoDTO tituloSalvoDTO) {
        TituloSalvo tituloSalvo = toEntity(tituloSalvoDTO);
        if (tituloSalvo.getAssistidoEm() != null) {
            tituloSalvo.setStatus(Status.ASSISTIDO);
        }
        return toDto(tituloRepository.save(tituloSalvo));
    }

    public List<TituloSalvoDTO> buscarTitulos(String titulo) {
        List<TituloSalvo> titulosSalvos;
        if (titulo == null || titulo.isBlank()) {
            titulosSalvos = tituloRepository.findAll();
        } else {
            titulosSalvos = tituloRepository.findByTituloContainingIgnoreCase(titulo);
        }
        return titulosSalvos.stream()
                .map(this::toDto)
                .toList();
    }

    public TituloSalvoDTO buscarPorId(Long id) {
        return toDto(buscarEntidadePorId(id));
    }

    public TituloSalvoDTO atualizarTitulo(Long id, AtualizarTituloDTO atualizarTituloDTO) {
        TituloSalvo tituloSalvo = buscarEntidadePorId(id);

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

        return toDto(tituloRepository.save(tituloSalvo));
    }

    public void deletarTitulo(Long id) {
        TituloSalvo tituloSalvo = buscarEntidadePorId(id);
        tituloRepository.delete(tituloSalvo);
    }

    private TituloSalvo buscarEntidadePorId(Long id) {
        return tituloRepository.findById(id)
                .orElseThrow(() -> new TituloNaoEncontradoException(id));
    }

    private TituloSalvoDTO toDto(TituloSalvo tituloSalvo) {
        return new TituloSalvoDTO(tituloSalvo.getId(), tituloSalvo.getTmdbId(), tituloSalvo.getTitulo(),
                tituloSalvo.getTipo(), tituloSalvo.getAno(), tituloSalvo.getNotaPessoal(), tituloSalvo.getComentario(),
                tituloSalvo.getCriadoEm(), tituloSalvo.getAssistidoEm(), tituloSalvo.getStatus());

    }

    private TituloSalvo toEntity(TituloSalvoDTO tituloSalvoDTO) {
        return new TituloSalvo(tituloSalvoDTO.getTmdbId(), tituloSalvoDTO.getTitulo(), tituloSalvoDTO.getTipo(),
                tituloSalvoDTO.getAno(), tituloSalvoDTO.getNotaPessoal(), tituloSalvoDTO.getComentario(),
                tituloSalvoDTO.getAssistidoEm(), tituloSalvoDTO.getStatus());
    }
}
