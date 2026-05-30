package com.coworking.controller;

import com.coworking.converter.BranchConverter;
import com.coworking.dto.BranchDto;
import com.coworking.model.Branch;
import com.coworking.service.BranchService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;
import java.util.stream.Collectors;

@Controller
public class AppController {

    private final BranchService branchService;
    private final BranchConverter branchConverter;

    public AppController(BranchService branchService, BranchConverter branchConverter) {
        this.branchService = branchService;
        this.branchConverter = branchConverter;
    }

    @GetMapping("/")
    public String home(Model model) {
        List<Branch> branches = branchService.getAllBranches();
        List<BranchDto> branchDtos = branches.stream()
                .map(branchConverter::toDto)
                .collect(Collectors.toList());
        model.addAttribute("branches", branchDtos);
        return "index";
    }
}