package com.coworking.service;

import com.coworking.model.Branch;
import com.coworking.repository.BranchRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BranchService {

    private static final Logger log = LoggerFactory.getLogger(BranchService.class);

    private final BranchRepository branchRepository;

    public BranchService(BranchRepository branchRepository) {
        this.branchRepository = branchRepository;
    }

    public List<Branch> getAllBranches() {
        try {
            return branchRepository.findAll();
        } catch (Exception e) {
            log.error("Ошибка получения филиалов: {}", e.getMessage());
            return List.of();
        }
    }

    public Branch getBranchById(Long id) {
        try {
            return branchRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Филиал не найден"));
        } catch (Exception e) {
            log.error("Ошибка получения филиала: {}", e.getMessage());
            throw new RuntimeException("Филиал не найден");
        }
    }

    public void createBranch(Branch branch) {
        try {
            branchRepository.save(branch);
            log.info("Филиал создан: {}", branch.getName());
        } catch (Exception e) {
            log.error("Ошибка создания филиала: {}", e.getMessage());
            throw new RuntimeException("Ошибка создания филиала");
        }
    }

    public void updateBranch(Long id, String name, String address, String phone, String description) {
        try {
            Branch branch = branchRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Филиал не найден"));
            branch.setName(name);
            branch.setAddress(address);
            branch.setPhone(phone);
            branch.setDescription(description);
            branchRepository.save(branch);
            log.info("Филиал обновлен: {}", id);
        } catch (Exception e) {
            log.error("Ошибка обновления филиала: {}", e.getMessage());
            throw new RuntimeException("Ошибка обновления филиала");
        }
    }

    public void deleteBranch(Long id) {
        try {
            branchRepository.deleteById(id);
            log.info("Филиал удален: {}", id);
        } catch (Exception e) {
            log.error("Ошибка удаления филиала: {}", e.getMessage());
            throw new RuntimeException("Ошибка удаления филиала");
        }
    }
}