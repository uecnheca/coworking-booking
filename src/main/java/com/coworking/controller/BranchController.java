package com.coworking.controller;

import com.coworking.converter.BranchConverter;
import com.coworking.dto.BranchDto;
import com.coworking.model.Branch;
import com.coworking.service.BranchService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/branches")
public class BranchController {

    private final BranchService branchService;
    private final BranchConverter branchConverter;  // Добавить

    public BranchController(BranchService branchService, BranchConverter branchConverter) {
        this.branchService = branchService;
        this.branchConverter = branchConverter;
    }

    @GetMapping("/{id}")
    public String getBranchPage(@PathVariable Long id, Model model) {
        Branch branch = branchService.getBranchById(id);
        BranchDto branchDto = branchConverter.toDto(branch);  // Конвертируем в DTO
        model.addAttribute("branch", branchDto);
        return "branch-detail";
    }
}