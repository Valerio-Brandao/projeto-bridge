package com.valerio.bridge.concrete.documents;

import com.valerio.bridge.abstraction.Documento;
import com.valerio.bridge.implementation.GeradorArquivo;

public class PropostaComercial extends Documento {
    private String cliente;
    private double valor;

    public PropostaComercial(GeradorArquivo gerador, String cliente,
                             double valor) {
        super(gerador);
        this.cliente = cliente;
        this.valor = valor;
    }

    @Override
    public String gerar() {
        String conteudo = "Proposta Comercial para: " + cliente + " | Valor: R$ " + valor;
        return gerador.escrever(conteudo);
    }
}
