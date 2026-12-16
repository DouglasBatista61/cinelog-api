package br.com.cinelog.cinelog_api.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Map;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ErroResposta {

    private Integer status;
    private String mensagem;
    private Map<String, String> campos;

}
