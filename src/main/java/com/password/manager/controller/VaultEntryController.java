package com.password.manager.controller;

import com.password.manager.dto.VaultEntryDto;
import com.password.manager.enums.PassSymbols;
import com.password.manager.model.VaultEntryModel;
import com.password.manager.service.VaultEntryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/vaultEntry")
@CrossOrigin("*")
public class VaultEntryController {
    private final VaultEntryService vaultEntryService;

    public VaultEntryController(VaultEntryService vaultEntryService){
        this.vaultEntryService = vaultEntryService;
    }

    @GetMapping("/{id}")
    public VaultEntryModel getPasswordById(@PathVariable Long id){
        return vaultEntryService.getById(id);
    }

    @GetMapping("/all")
    public List<VaultEntryModel> getAllPasswords(){
        return vaultEntryService.getAllPasswords();
    }

    @PostMapping("/")
    public ResponseEntity<VaultEntryDto> createPassword(@RequestBody VaultEntryDto vaultEntry, @RequestParam boolean autoGenPass, @RequestParam int length, @RequestParam List<PassSymbols> symbols){
        VaultEntryModel vaultEntryModel = vaultEntryService.createPassword(vaultEntry.mapToEntity(), autoGenPass, length, symbols);
        VaultEntryDto updatedDto = new VaultEntryDto(vaultEntryModel);
        return ResponseEntity.ok(updatedDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePassword(@PathVariable Long id){
            vaultEntryService.deletePassword(id);
            return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<VaultEntryDto> updateVaultEntry(@PathVariable Long id, @RequestBody VaultEntryDto updatedVaultEntry){
        VaultEntryModel vaultEntryModel = vaultEntryService.updateVaultEntry(id, updatedVaultEntry.mapToEntity());
        VaultEntryDto updatedDto = new VaultEntryDto(vaultEntryModel);
        return ResponseEntity.ok(updatedDto);
    }
}


