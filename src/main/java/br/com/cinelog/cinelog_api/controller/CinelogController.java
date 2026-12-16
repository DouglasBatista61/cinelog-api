package br.com.cinelog.cinelog_api.controller;

import br.com.cinelog.cinelog_api.dto.AtualizarTituloDTO;
import br.com.cinelog.cinelog_api.dto.TituloSalvoDTO;
import br.com.cinelog.cinelog_api.service.CinelogService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/titulos")
public class CinelogController {

    private final CinelogService cinelogService;

    public CinelogController(CinelogService cinelogService) {
        this.cinelogService = cinelogService;
    }

    @PostMapping
    public ResponseEntity<TituloSalvoDTO> adicionarTitulo(@Valid @RequestBody TituloSalvoDTO tituloSalvoDTO) {
        TituloSalvoDTO tituloNovo = cinelogService.adicionarTitulo(tituloSalvoDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(tituloNovo);
    }

    @GetMapping
    public ResponseEntity<List<TituloSalvoDTO>> listarTitulos
            (@RequestParam(required = false) String titulo) {
        return ResponseEntity.ok(cinelogService.buscarTitulos(titulo));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TituloSalvoDTO> buscaPorId(@PathVariable Long id) {
        return ResponseEntity.ok(cinelogService.buscarPorId(id));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<TituloSalvoDTO> atualizarTitulo(
            @PathVariable Long id, @Valid @RequestBody AtualizarTituloDTO atualizarTituloDTO) {
        return ResponseEntity.ok(cinelogService.atualizarTitulo(id, atualizarTituloDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarTitulo(@PathVariable Long id) {
        cinelogService.deletarTitulo(id);
        return ResponseEntity.noContent().build();
    }
}

