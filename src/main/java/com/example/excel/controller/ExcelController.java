package com.example.excel.controller;

import com.example.excel.model.Pessoa;
import com.example.excel.repository.PessoaRepository;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.io.ByteArrayOutputStream;
import java.util.List;

@RestController
@RequestMapping("/api")
public class ExcelController {

    private final PessoaRepository repository;

    public ExcelController(PessoaRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/excel")
    public ResponseEntity<byte[]> generateExcel() {
        try (Workbook workbook = new XSSFWorkbook(); ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            Sheet sheet = workbook.createSheet("Pessoas");

            Row header = sheet.createRow(0);
            header.createCell(0).setCellValue("ID");
            header.createCell(1).setCellValue("Nome");
            header.createCell(2).setCellValue("Idade");

            List<Pessoa> pessoas = repository.findAll();
            int rowIdx = 1;
            for (Pessoa pessoa : pessoas) {
                Row row = sheet.createRow(rowIdx++);
                row.createCell(0).setCellValue(pessoa.getId());
                row.createCell(1).setCellValue(pessoa.getNome());
                row.createCell(2).setCellValue(pessoa.getIdade());
            }

            workbook.write(out);

            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=pessoas.xlsx")
                    .contentType(MediaType.APPLICATION_OCTET_STREAM)
                    .body(out.toByteArray());

        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
}
