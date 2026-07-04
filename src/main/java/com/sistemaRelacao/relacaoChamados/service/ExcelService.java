package com.sistemaRelacao.relacaoChamados.service;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.apache.poi.ss.usermodel.CellType;

import com.sistemaRelacao.relacaoChamados.dto.ChamadoDTO;
import com.sistemaRelacao.relacaoChamados.model.UnidadeSaude;
import com.sistemaRelacao.relacaoChamados.repository.UnidadeSaudeRepository;

@Service
public class ExcelService {

    @Autowired
    private UnidadeSaudeRepository unidadeRepository;

    public List<ChamadoDTO> lerArquivo(MultipartFile arquivo)
            throws Exception {

        List<ChamadoDTO> chamados = new ArrayList<>();

        Workbook workbook =
                WorkbookFactory.create(
                        arquivo.getInputStream());

        Sheet sheet = workbook.getSheetAt(0);

        boolean primeiraLinha = true;

        for (Row row : sheet) {

            if (primeiraLinha) {
                primeiraLinha = false;
                continue;
            }

            String numero =
                    obterValor(row.getCell(0));

            String unidadeOriginal =
                    obterValor(row.getCell(1));

                    if (numero.isBlank() && unidadeOriginal.isBlank()) {
    continue;
}

            String data =
                    obterValor(row.getCell(2));

            String assunto =
                    obterValor(row.getCell(3));

            String solicitante =
                    obterValor(row.getCell(4));

            String unidadeLimpa =
                    extrairNomeUnidade(unidadeOriginal);

            unidadeLimpa =
                    removerAcentos(unidadeLimpa)
                            .toUpperCase()
                            .trim();

            String setor = "NÃO ENCONTRADO";

            Optional<UnidadeSaude> unidadeBd =
                    unidadeRepository
                            .findByNomeIgnoreCase(unidadeLimpa);

            if (unidadeBd.isPresent()) {

                setor =
                        unidadeBd.get()
                                 .getSetor()
                                 .getNome();
            } else {

    System.out.println(
            "UNIDADE NÃO ENCONTRADA: "
            + unidadeLimpa);
}

            ChamadoDTO chamado =
                    new ChamadoDTO(
                            numero,
                            unidadeLimpa,
                            data,
                            assunto,
                            solicitante,
                            setor);

            chamados.add(chamado);
        }

        workbook.close();

        return chamados;
    }

    private String obterValor(Cell cell) {

    if (cell == null) {
        return "";
    }

    if (cell.getCellType() == CellType.NUMERIC) {

        if (DateUtil.isCellDateFormatted(cell)) {

            java.util.Date data = cell.getDateCellValue();

            java.text.SimpleDateFormat formato =
                    new java.text.SimpleDateFormat("dd/MM/yyyy");

            return formato.format(data);
        }

        double valor = cell.getNumericCellValue();

        if (valor == (long) valor) {
            return String.valueOf((long) valor);
        }

        return String.valueOf(valor);
    }

    return cell.toString().trim();
}

    private String extrairNomeUnidade(String texto) {

        if (texto == null) {
            return "";
        }

        texto = texto.trim();

        if (texto.contains("»")) {

            String[] partes = texto.split("»");

            texto = partes[partes.length - 1].trim();
        }

        return texto;
    }

    private String removerAcentos(String texto) {

        if (texto == null) {
            return "";
        }

        return Normalizer
                .normalize(texto, Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "");
    }
}