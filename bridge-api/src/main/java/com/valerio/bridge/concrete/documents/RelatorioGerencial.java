package com.valerio.bridge.concrete.documents;

import com.valerio.bridge.abstraction.Documento;
import com.valerio.bridge.implementation.GeradorArquivo;

public class RelatorioGerencial extends Documento {

    private String titulo;
    private String analise;

    public RelatorioGerencial(GeradorArquivo gerador, String titulo, String analise){
        super(gerador);
        this.titulo = titulo;
        this.analise = analise;
    }

    @Override
    public String gerar() {
        return gerador.escrever("Relatório: " + titulo + " - " + analise);
    }
}