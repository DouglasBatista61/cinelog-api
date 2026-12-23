package br.com.cinelog.cinelog_api.model;

public enum Status {

    NA_LISTA("Na lista"),
    ASSISTIDO("Assistido"),
    NAO_ASSISTIDO("Não assistido"),
    ASSISTINDO("Assistindo"),
    VOU_ASSISTIR("Vou assistir");


    private final String descricao;

    Status(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
