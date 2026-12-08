package br.com.cinelog.cinelog_api.dto;

import br.com.cinelog.cinelog_api.model.Status;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TituloSalvoDTO {

    private Long id;

    private Long tmdbId;
    private String titulo;
    private String tipo;
    private Integer ano;
    private Status status;
}
