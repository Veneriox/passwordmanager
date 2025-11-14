package com.password.manager.dto;

import com.password.manager.model.UserModel;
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
public class UserDto {
    private Long id;

    private String username;

    private String mail;

    private String password;

    private List<VaultDto> vaults;

    public UserDto(UserModel userModel){
        this.id = userModel.getId();
        this.username = userModel.getUsername();
        this.mail = userModel.getMail();
        this.password = userModel.getPassword();

        if(userModel.getVaults() != null) {
            List<VaultModel> vaultModels = userModel.getVaults();
            List<VaultDto> newVaultDtos = new ArrayList<>();
            for (VaultModel vaultModel : vaultModels) {
                VaultDto vaultDto = new VaultDto(vaultModel);
                newVaultDtos.add(vaultDto);
            }
            this.vaults = newVaultDtos;
        }
    }

    public UserModel mapToEntity(){
        UserModel userModel = new UserModel();
        userModel.setId(this.id);
        userModel.setUsername(this.username);
        userModel.setMail(this.mail);
        userModel.setPassword(this.password);

        if(this.vaults != null) {
            List<VaultDto> vaultDtoList = new ArrayList<>();
            vaultDtoList = this.vaults;
            List<VaultModel> newVaultModels = new ArrayList<>();
            for (VaultDto vaultDto : vaultDtoList) {
                newVaultModels.add(vaultDto.mapToEntity());
            }
            userModel.setVaults(newVaultModels);
        }

        return userModel;
    }
}
