package com.password.manager.repository;

import com.password.manager.model.VaultEntryModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VaultEntryRepo extends JpaRepository<VaultEntryModel, Long> {

}
