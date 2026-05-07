package com.valerio.bridge.abstraction;

import com.valerio.bridge.implementation.GeradorArquivo;

public abstract class Documento {

    protected GeradorArquivo gerador;

    public Documento(GeradorArquivo gerador){
        this.gerador = gerador;
    }

    public abstract String gerar();
}
