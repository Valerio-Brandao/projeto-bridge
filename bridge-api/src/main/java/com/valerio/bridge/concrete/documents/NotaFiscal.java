package com.valerio.bridge.concrete.documents;

import com.valerio.bridge.abstraction.Documento;
import com.valerio.bridge.implementation.GeradorArquivo;
import java.util.List;

public class NotaFiscal extends Documento {

    private String cliente;
    private List<String> itens;
    private double valorTotal;

    public NotaFiscal(GeradorArquivo gerador, String cliente, List<String> itens, double valorTotal) {
        super(gerador);
        this.cliente = cliente;
        this.itens = itens;
        this.valorTotal = valorTotal;
    }

    @Override
    public String gerar() {
        String conteudo = "Nota Fiscal - Cliente: " + cliente +
                " | Itens: " + itens +
                " | Total: R$ " + valorTotal;
        return gerador.escrever(conteudo);
    }
}