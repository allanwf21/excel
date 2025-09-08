package com.example.excel.service;

import com.example.excel.model.Pessoa;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;

@Service
public class ExcelService {

    public ByteArrayInputStream gerarExcel(List<Pessoa> pessoas) throws IOException {
        try (Workbook workbook = new XSSFWorkbook()) {
            Sheet sheet = workbook.createSheet("Clientes");

            Row header = sheet.createRow(0);
            header.createCell(0).setCellValue("ID");
            header.createCell(1).setCellValue("Nome");
            header.createCell(2).setCellValue("Idade");
            header.createCell(3).setCellValue("Email");

            int rowIdx = 1;
            for (Pessoa pessoa : pessoas) {
                Row row = sheet.createRow(rowIdx++);
                row.createCell(0).setCellValue(pessoa.getId());
                row.createCell(1).setCellValue(pessoa.getNome());
                row.createCell(2).setCellValue(pessoa.getIdade());
                row.createCell(3).setCellValue(pessoa.getEmail());
            }

            ByteArrayOutputStream out = new ByteArrayOutputStream();
            workbook.write(out);
            return new ByteArrayInputStream(out.toByteArray());
        }
    }
}
