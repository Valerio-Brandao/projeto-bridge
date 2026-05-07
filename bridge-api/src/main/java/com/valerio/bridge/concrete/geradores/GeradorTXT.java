package com.valerio.bridge.concrete.geradores;

import com.valerio.bridge.implementation.GeradorArquivo;

public class GeradorTXT implements GeradorArquivo {

    @Override
    public String escrever(String conteudo) {
        return "-- Gerando Saída TXT --\n" + conteudo + "\n-- Fim do TXT --";
    }
}
