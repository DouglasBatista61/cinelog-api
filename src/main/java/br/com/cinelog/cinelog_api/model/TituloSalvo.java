package br.com.cinelog.cinelog_api.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TituloSalvo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long tmdbId;
    private String titulo;
    private String tipo;
    private Integer ano;
    private Integer notaPessoal;
    private String comentario;

    @Column(updatable = false)
    private LocalDateTime criadoEm;
    private LocalDateTime assistidoEm;

    @Enumerated(EnumType.STRING)
    private Status status;

    @PrePersist
    private void aoCriar() {
        this.criadoEm = LocalDateTime.now().truncatedTo(ChronoUnit.MICROS);
    }


    public TituloSalvo(Long tmdbId, String titulo, String tipo, Integer ano, Integer notaPessoal, String comentario,
                       LocalDateTime criadoEm, LocalDateTime assistidoEm, Status status) {
        this.tmdbId = tmdbId;
        this.titulo = titulo;
        this.tipo = tipo;
        this.ano = ano;
        this.notaPessoal = notaPessoal;
        this.comentario = comentario;
        this.criadoEm = criadoEm;
        this.assistidoEm = assistidoEm;
        this.status = status;
    }
}
