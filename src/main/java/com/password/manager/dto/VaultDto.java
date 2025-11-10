package com.password.manager.dto;

import com.password.manager.model.VaultEntryModel;
import com.password.manager.model.VaultModel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class VaultDto {
    private Long id;

    private String title;

    private List<VaultEntryDto> vaultEntryDtos;

    public VaultDto(VaultModel vaultModel){
        this.id = vaultModel.getId();
        this.title = vaultModel.getTitle();

        List<VaultEntryModel> vaultEntryModels = vaultModel.getVaultEntryModels();
        List<VaultEntryDto> newVaultEntryDtos = new ArrayList<>();
        for(VaultEntryModel vaultEntryModel : vaultEntryModels){
            VaultEntryDto vaultEntryDto = new VaultEntryDto(vaultEntryModel);
            newVaultEntryDtos.add(vaultEntryDto);
        }
        this.vaultEntryDtos = newVaultEntryDtos;
    }

    public VaultModel mapToEntity(){
        VaultModel vaultModel = new VaultModel();
        vaultModel.setId(this.id);
        vaultModel.setTitle(this.title);

        List<VaultEntryDto> vaultEntryDtoList = new ArrayList<>();
        vaultEntryDtos = this.vaultEntryDtos;
        List<VaultEntryModel> newVaultEntryModels = new ArrayList<>();
        for(VaultEntryDto vaultEntryDto : vaultEntryDtoList){
            newVaultEntryModels.add(vaultEntryDto.mapToEntity());
        }
        vaultModel.setVaultEntryModels(newVaultEntryModels);

        return vaultModel;
    }
}
