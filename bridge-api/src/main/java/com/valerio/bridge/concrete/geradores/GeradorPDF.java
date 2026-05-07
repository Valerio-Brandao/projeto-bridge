package com.valerio.bridge.concrete.geradores;

import com.valerio.bridge.implementation.GeradorArquivo;

public class GeradorPDF implements GeradorArquivo {

    @Override
    public String escrever(String conteudo) {
        String pdf = "--- DOCUMENTO PDF ---\n" + conteudo.replace("\n", "\n | ");
        return pdf;
    }
}
