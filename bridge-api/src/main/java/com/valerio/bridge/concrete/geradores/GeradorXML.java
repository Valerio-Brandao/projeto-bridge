package com.valerio.bridge.concrete.geradores;

import com.valerio.bridge.implementation.GeradorArquivo;

public class GeradorXML implements GeradorArquivo {
    @Override
    public String escrever(String conteudo) {

        String formatado = conteudo.replace("\n", " ");
        StringBuilder xml = new StringBuilder();
        xml.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
        xml.append("<documento>\n");
        xml.append("  <conteudo>").append(formatado).append("</conteudo>\n");
        xml.append("</documento>");
        return xml.toString();
    }
}