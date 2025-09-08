package com.example.excel.controller;


import com.example.excel.model.Pessoa;
import com.example.excel.repository.PessoaRepository;
import com.example.excel.service.ExcelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/excel")
public class ExcelController {

    private final PessoaRepository pessoaRepository;
    private final ExcelService excelService;

    public ExcelController(PessoaRepository pessoaRepository, ExcelService excelService) {
        this.pessoaRepository = pessoaRepository;
        this.excelService = excelService;
    }

    @GetMapping("/pessoas")
    public ResponseEntity<byte[]> baixarExcel() throws IOException {
        List<Pessoa> pessoas = pessoaRepository.findAll();
        ByteArrayInputStream stream = excelService.gerarExcel(pessoas);

        HttpHeaders headers = new HttpHeaders();
        headers.add("Content-Disposition", "attachment; filename=pessoas.xlsx");

        return ResponseEntity
                .ok()
                .headers(headers)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(stream.readAllBytes());
    }
}
