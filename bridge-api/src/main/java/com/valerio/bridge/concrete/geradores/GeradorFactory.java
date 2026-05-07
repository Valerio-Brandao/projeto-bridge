package com.valerio.bridge.concrete.geradores;

import com.valerio.bridge.implementation.GeradorArquivo;

public class GeradorFactory {
    public static GeradorArquivo criar(String tipo) {

        if (tipo.equalsIgnoreCase("JSON")) {
            return new GeradorJSON();
        } else if (tipo.equalsIgnoreCase("HTML")) {
            return new GeradorHTML();
        } else if (tipo.equalsIgnoreCase("XML")) {
            return new GeradorXML();
        } else if (tipo.equalsIgnoreCase("PDF")) {
            return new GeradorPDF();
        } else {
            return new GeradorTXT();
        }
    }
}