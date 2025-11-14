package com.password.manager.service;

import com.password.manager.dto.VaultEntryDto;
import com.password.manager.model.VaultEntryModel;
import com.password.manager.model.VaultModel;
import com.password.manager.repository.VaultRepo;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@Service
public class VaultService {
    private final VaultRepo vaultRepo;

    public VaultModel getById(Long id){
        return vaultRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Vault not found with id: " + id));
    }

    public List<VaultModel> getAllVaults(){
        return vaultRepo.findAll();
    }

    public VaultModel createVault(VaultModel vaultModel){
        return vaultRepo.save(vaultModel);
    }

    @Transactional
    public void deleteVault(Long id){
        vaultRepo.deleteById((id));
    }

    public VaultModel updateVault(Long id, VaultModel updatedVaultModel){
        VaultModel existingVaultModel = vaultRepo.getById(id);

        existingVaultModel.setTitle(updatedVaultModel.getTitle());
        existingVaultModel.setVaultEntryModels(updatedVaultModel.getVaultEntryModels());

        return vaultRepo.save(existingVaultModel);
    }

    public List<VaultEntryDto> searchInVault(String searchTerm, Long id){
        List<VaultEntryModel> includesSearch = new ArrayList<>();
        List<VaultEntryModel> allVaultEntries = this.getById(id).getVaultEntryModels();
        for(VaultEntryModel vaultEntry : allVaultEntries){
            if(vaultEntry.getTitle().toLowerCase().contains(searchTerm.toLowerCase())){
                includesSearch.add(vaultEntry);
            }
        }
        List<VaultEntryDto> vaultEntryDtos = new ArrayList<>();
        for(VaultEntryModel vaultEntryModel : includesSearch){
            vaultEntryDtos.add(new VaultEntryDto(vaultEntryModel));
        }
        return vaultEntryDtos;
    }
}
