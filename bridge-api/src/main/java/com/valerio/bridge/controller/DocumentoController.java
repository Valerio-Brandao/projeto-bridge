package com.valerio.bridge.controller;

import com.valerio.bridge.abstraction.Documento;
import com.valerio.bridge.concrete.documents.*;
import com.valerio.bridge.concrete.geradores.GeradorFactory;
import com.valerio.bridge.implementation.GeradorArquivo;
import com.valerio.bridge.dto.DocumentoRequest;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/documentos")
@CrossOrigin(origins = "http://localhost:3000")
public class DocumentoController {

    @PostMapping("/gerar")
    public String gerarDocumento(@RequestBody DocumentoRequest request) {

        GeradorArquivo gerador = GeradorFactory.criar(request.getFormato());
        Documento doc;

        switch (request.getTipo().toUpperCase()) {
            case "NOTA":
                ArrayList<String> itens = new ArrayList<>();
                itens.add("Serviço Web");
                doc = new NotaFiscal(gerador, request.getCliente(), itens, request.getValor());
                break;
            case "RELATORIO":
                doc = new RelatorioGerencial(gerador, "Relatório Mensal", "Resultados excelentes");
                break;
            case "PROPOSTA":
                doc = new PropostaComercial(gerador, request.getCliente(), request.getValor());
                break;
            default:
                doc = new ContratoSimplificado(gerador, request.getCliente(), "Serviços Gerais");
        }
        return doc.gerar();
    }
}