package com.sistemaRelacao.relacaoChamados.dto;

public class ChamadoDTO {

    private String numero;
    private String unidade;
    private String data;
    private String assunto;
    private String solicitante;
    private String setor;

    public ChamadoDTO() {
    }

    public ChamadoDTO(
            String numero,
            String unidade,
            String data,
            String assunto,
            String solicitante,
            String setor) {

        this.numero = numero;
        this.unidade = unidade;
        this.data = data;
        this.assunto = assunto;
        this.solicitante = solicitante;
        this.setor = setor;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getUnidade() {
        return unidade;
    }

    public void setUnidade(String unidade) {
        this.unidade = unidade;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getAssunto() {
        return assunto;
    }

    public void setAssunto(String assunto) {
        this.assunto = assunto;
    }

    public String getSolicitante() {
        return solicitante;
    }

    public void setSolicitante(String solicitante) {
        this.solicitante = solicitante;
    }

    public String getSetor() {
        return setor;
    }

    public void setSetor(String setor) {
        this.setor = setor;
    }
}