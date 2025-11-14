package com.password.manager.controller;

import com.password.manager.dto.VaultEntryDto;
import com.password.manager.enums.PassSymbols;
import com.password.manager.model.VaultEntryModel;
import com.password.manager.service.VaultEntryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/vault/{idVault}/vaultEntry")
@CrossOrigin("*")
public class VaultEntryController {
    private final VaultEntryService vaultEntryService;

    public VaultEntryController(VaultEntryService vaultEntryService){
        this.vaultEntryService = vaultEntryService;
    }

    @GetMapping("/{idEntry}")
    public VaultEntryModel getPasswordById(@PathVariable Long idEntry){
        return vaultEntryService.getById(idEntry);
    }

    @GetMapping("/all")
    public List<VaultEntryModel> getAllPasswords(){
        return vaultEntryService.getAllPasswords();
    }

    @PostMapping("/")
    public ResponseEntity<List<VaultEntryDto>> createPassword(@PathVariable Long idVault, @RequestBody VaultEntryDto vaultEntry, @RequestParam boolean autoGenPass, @RequestParam int length, @RequestParam List<PassSymbols> symbols){
        List<VaultEntryModel> vaultEntryModels = vaultEntryService.createPassword(vaultEntry.mapToEntity(), autoGenPass, length, symbols, idVault);
        List<VaultEntryDto> updatedDto = new ArrayList<>();
        for(VaultEntryModel vaultEntryModel : vaultEntryModels){
            updatedDto.add(new VaultEntryDto(vaultEntryModel));
        }
        return ResponseEntity.ok(updatedDto);
    }

    @DeleteMapping("/{idEntry}")
    public ResponseEntity<Void> deletePassword(@PathVariable Long idEntry){
            vaultEntryService.deletePassword(idEntry);
            return ResponseEntity.noContent().build();
    }

    @PutMapping("/{idEntry}")
    public ResponseEntity<VaultEntryDto> updateVaultEntry(@PathVariable Long idEntry, @PathVariable Long idVault, @RequestBody VaultEntryDto updatedVaultEntry){
        VaultEntryModel updatedVaultEntryModels = updatedVaultEntry.mapToEntity();

        VaultEntryModel vaultEntryModel = vaultEntryService.updateVaultEntry(idEntry, updatedVaultEntryModels);
        VaultEntryDto updatedDto = new VaultEntryDto(vaultEntryModel);
        return ResponseEntity.ok(updatedDto);
    }
}


