package com.password.manager.dto;

import com.password.manager.model.VaultEntryModel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class VaultEntryDto {
    private Long id;

    private String title;

    private String username;

    private String password;

    private String notes;

    private String url;

    public VaultEntryDto(VaultEntryModel vaultEntryModels) {
            this.id = vaultEntryModels.getId();
            this.title = vaultEntryModels.getTitle();
            this.username = vaultEntryModels.getUsername();
            this.password = vaultEntryModels.getPassword();
            this.notes = vaultEntryModels.getNotes();
            this.url = vaultEntryModels.getUrl();
    }

    public VaultEntryModel mapToEntity(){
        VaultEntryModel vaultEntryModel = new VaultEntryModel();
        vaultEntryModel.setId(this.id);
        vaultEntryModel.setTitle(this.title);
        vaultEntryModel.setUsername(this.username);
        vaultEntryModel.setPassword(this.password);
        vaultEntryModel.setNotes(this.notes);
        vaultEntryModel.setUrl(this.url);

        return vaultEntryModel;
    }
}
