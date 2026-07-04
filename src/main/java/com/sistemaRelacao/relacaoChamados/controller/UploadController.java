package com.sistemaRelacao.relacaoChamados.controller;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import com.sistemaRelacao.relacaoChamados.dto.ChamadoDTO;
import com.sistemaRelacao.relacaoChamados.service.ExcelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.multipart.MultipartFile;

@Controller
public class UploadController {

    @Autowired
    private ExcelService excelService;

    @PostMapping("/upload")
    public String uploadArquivo(MultipartFile arquivo, Model model) {
        try {
            List<ChamadoDTO> chamados = excelService.lerArquivo(arquivo);

            Map<String, List<ChamadoDTO>> chamadosPorSetor = new LinkedHashMap<>();
            chamadosPorSetor.put("Setor 1", new ArrayList<>());
            chamadosPorSetor.put("Setor 2", new ArrayList<>());
            chamadosPorSetor.put("Setor 3", new ArrayList<>());
            chamadosPorSetor.put("NÃO ENCONTRADO", new ArrayList<>());

            for (ChamadoDTO chamado : chamados) {
                String setor = chamado.getSetor();
                if (!chamadosPorSetor.containsKey(setor)) {
                    chamadosPorSetor.put(setor, new ArrayList<>());
                }
                chamadosPorSetor.get(setor).add(chamado);
            }

            model.addAttribute("chamadosPorSetor", chamadosPorSetor);
            return "resultado";

        } catch (Exception e) {
            model.addAttribute("mensagem", e.getMessage());
            return "resultado";
        }
    }
}