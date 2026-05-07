package com.valerio.bridge.concrete.geradores;

import com.valerio.bridge.implementation.GeradorArquivo;

public class GeradorHTML implements GeradorArquivo {

    @Override
    public String escrever(String conteudo) {
        StringBuilder html = new StringBuilder();
        html.append("<html><body>\n");
        html.append("<h1>Conteúdo do Documento</h1>\n");
        html.append("<pre>").append(conteudo).append("</pre>\n");
        html.append("</body></html>");
        return html.toString();
    }
}
