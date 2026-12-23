package br.com.cinelog.cinelog_api.dto;

import br.com.cinelog.cinelog_api.model.Status;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class AtualizarTituloDTO {

    @Max(value = 10, message = "A nota deve ser de 1 a 10")
    @Min(value = 1, message = "A nota deve ser de 1 a 10")
    private Integer notaPessoal;

    @Size(max = 200, message = "Comentário com máximo de 200 caracteres")
    private String comentario;
    private Status status;

    @PastOrPresent(message = "A data não pode ser futura")
    private LocalDateTime assistidoEm;
}