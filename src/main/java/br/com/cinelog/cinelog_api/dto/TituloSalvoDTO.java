package br.com.cinelog.cinelog_api.dto;

import br.com.cinelog.cinelog_api.model.Status;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TituloSalvoDTO {

    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    private Long tmdbId;

    @NotBlank(message = "Adicione um titulo")
    private String titulo;

    private String tipo;
    private Integer ano;
    private Integer notaPessoal;
    private String comentario;
    private LocalDateTime criadoEm;

    @PastOrPresent(message = "A data não pode ser futura")
    private LocalDateTime assistidoEm;

    private Status status;
}
