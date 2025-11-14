package com.password.manager.service;

import com.password.manager.enums.PassSymbols;
import com.password.manager.model.VaultEntryModel;
import com.password.manager.model.VaultModel;
import com.password.manager.repository.VaultEntryRepo;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.security.SecureRandom;

@AllArgsConstructor
@Service
public class VaultEntryService {
    private final VaultEntryRepo vaultEntryRepo;
    private final VaultService vaultService;

    public VaultEntryModel getById(Long id){
        return vaultEntryRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
    }

    public List<VaultEntryModel> getAllPasswords(){
        return vaultEntryRepo.findAll();
    }

    public List<VaultEntryModel> createPassword(VaultEntryModel vaultEntryModel, boolean autoGenPass, int length, List<PassSymbols> symbols, Long idVault){
        if(autoGenPass){
            vaultEntryModel.setPassword(this.autoGenPassword(length, symbols));
        }
        vaultEntryModel.setPassword(vaultEntryModel.getPassword());

        VaultModel vaultModel = vaultService.getById(idVault);
        List<VaultEntryModel> vaultEntryModels = vaultModel.getVaultEntryModels();
        vaultEntryModels.add(vaultEntryModel);
        vaultModel.setVaultEntryModels(vaultEntryModels);

        return vaultService.updateVault(idVault, vaultModel).getVaultEntryModels();

        //return vaultEntryRepo.save(vaultEntryModel);
    }

    public void deletePassword(Long id){
        vaultEntryRepo.deleteById(id);
    }

    public VaultEntryModel updateVaultEntry(Long id, VaultEntryModel updatedVaultEntryModel){
        VaultEntryModel existingVaultEntryModel = vaultEntryRepo.getById(id);

            existingVaultEntryModel.setTitle(updatedVaultEntryModel.getTitle());
            existingVaultEntryModel.setUsername(updatedVaultEntryModel.getUsername());
            existingVaultEntryModel.setPassword(updatedVaultEntryModel.getPassword());
            existingVaultEntryModel.setNotes(updatedVaultEntryModel.getNotes());
            existingVaultEntryModel.setUrl(updatedVaultEntryModel.getUrl());


        return vaultEntryRepo.save(existingVaultEntryModel);
    }

    private String autoGenPassword(int length, List<PassSymbols> symbols){ //auto-gens password when generatePassword == true
        String lowerCaseLetters = "abcdefghijklmnopqrstuvwxyz";
        String upperCaseLetters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String numbers = "0123456789";
        String specialChars = "!$%&()";
        String allowedSymbols = "";

        for(PassSymbols passSymbols : symbols) {
            if (passSymbols.equals(PassSymbols.UPPER_CASE)) {
                allowedSymbols += upperCaseLetters;
            } else if (passSymbols.equals(PassSymbols.LOWER_CASE)) {
                allowedSymbols += lowerCaseLetters;
            } else if (passSymbols.equals(PassSymbols.NUMBERS)) {
                allowedSymbols += numbers;
            } else if (passSymbols.equals(PassSymbols.SPECIAL_CHARS)) {
                allowedSymbols += specialChars;
            }
        }

        SecureRandom random = new SecureRandom();
        StringBuilder password = new StringBuilder(length);

        for(int i = 0; i < length; i++){
            int index = random.nextInt(allowedSymbols.length());
            password.append(allowedSymbols.charAt(index));
        }

        return password.toString();
    }
}
