package com.password.manager.controller;

import com.password.manager.dto.VaultDto;
import com.password.manager.dto.VaultEntryDto;
import com.password.manager.model.VaultEntryModel;
import com.password.manager.model.VaultModel;
import com.password.manager.service.VaultService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/vault")
@CrossOrigin("*")
public class VaultController {
    private final VaultService vaultService;

    public VaultController(VaultService vaultService){
        this.vaultService = vaultService;
    }

    @GetMapping("/{id}")
    public VaultModel getVaultById(@PathVariable Long id){
        return vaultService.getById(id);
    }

    @GetMapping("/all")
    public List<VaultModel> getAllVaults(){
        return vaultService.getAllVaults();
    }

    @PostMapping("/")
    public ResponseEntity<VaultDto> createVault(@RequestBody VaultDto vault){
        VaultModel vaultModel = vaultService.createVault(vault.mapToEntity());
        VaultDto updatedDto = new VaultDto(vaultModel);
        return ResponseEntity.ok(updatedDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVault(@PathVariable Long id){
        vaultService.deleteVault(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<VaultDto> updateVault(@PathVariable Long id, @RequestBody VaultDto updatedVault){
        VaultModel vaultModel = vaultService.updateVault(id, updatedVault.mapToEntity());
        VaultDto updatedDto = new VaultDto(vaultModel);
        return ResponseEntity.ok(updatedDto);
    }

    @PostMapping("/search/{id}")
    public List<VaultEntryDto> searchInVault(@RequestParam String searchTerm, @PathVariable Long id){
        return vaultService.searchInVault(searchTerm, id);
    }
}
