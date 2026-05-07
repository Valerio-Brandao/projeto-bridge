package com.valerio.bridge.concrete.geradores;

import com.valerio.bridge.implementation.GeradorArquivo;

public class GeradorJSON implements GeradorArquivo{

    @Override
    public String escrever(String conteudo) {
        StringBuilder json = new StringBuilder();
        json.append("{\n");
        json.append("  \"documento\": {\n");
        json.append("    \"conteudo\": \"").append(conteudo.replace("\n", " | ")).append("\"\n");
        json.append("  }\n");
        json.append("}");
        return json.toString();
    }
}
