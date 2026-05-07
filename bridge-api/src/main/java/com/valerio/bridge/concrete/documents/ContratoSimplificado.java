package com.valerio.bridge.concrete.documents;

import com.valerio.bridge.abstraction.Documento;
import com.valerio.bridge.implementation.GeradorArquivo;

public class ContratoSimplificado extends Documento {

    private String contratante;
    private String objeto;

    public ContratoSimplificado(GeradorArquivo gerador, String contratante, String objeto) {
        super(gerador);
        this.contratante = contratante;
        this.objeto = objeto;
    }

    @Override
    public String gerar() {
        String conteudo = "CONTRATO DE PRESTAÇÃO DE SERVIÇO\n" +
                "Contratante: " + contratante + "\n" +
                "Objeto do Contrato: " + objeto;
        return gerador.escrever(conteudo);
    }
}