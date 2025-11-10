package com.password.manager.dto;

import com.password.manager.model.VaultEntryModel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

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

    public VaultEntryDto(VaultEntryModel vaultEntryModel) {
        this.id = vaultEntryModel.getId();
        this.title = vaultEntryModel.getTitle();
        this.username = vaultEntryModel.getUsername();
        this.password = vaultEntryModel.getPassword();
        this.notes = vaultEntryModel.getNotes();
        this.url = vaultEntryModel.getUrl();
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
