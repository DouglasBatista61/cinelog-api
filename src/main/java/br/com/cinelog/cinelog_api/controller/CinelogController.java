package br.com.cinelog.cinelog_api.controller;

import br.com.cinelog.cinelog_api.dto.TituloSalvoDTO;
import br.com.cinelog.cinelog_api.service.CinelogService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class CinelogController {

    private final CinelogService cinelogService;

    public CinelogController(CinelogService cinelogService) {
        this.cinelogService = cinelogService;
    }

    @PostMapping("/adicionartitulo")
    public ResponseEntity<TituloSalvoDTO> adicionarTitulo(@RequestBody TituloSalvoDTO tituloSalvoDTO) {
        TituloSalvoDTO tituloNovo = cinelogService.adicionarTitulo(tituloSalvoDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(tituloNovo);
    }

    @GetMapping("/listartitulos")
    public ResponseEntity<List<TituloSalvoDTO>> listarTitulos
            (@RequestParam(required = false) String titulo) {
        return ResponseEntity.ok(cinelogService.buscarTitulos(titulo));
    }
}
