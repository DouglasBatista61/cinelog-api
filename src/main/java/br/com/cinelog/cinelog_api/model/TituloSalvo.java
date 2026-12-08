package br.com.cinelog.cinelog_api.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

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

    @Enumerated
    private Status status;

    public TituloSalvo(Long tmdbId, String titulo, String tipo, Integer ano, Status status) {
        this.tmdbId = tmdbId;
        this.titulo = titulo;
        this.tipo = tipo;
        this.ano = ano;
        this.status = status;
    }
}
