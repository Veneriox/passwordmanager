package com.password.manager.repository;

import com.password.manager.model.VaultModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VaultRepo extends JpaRepository<VaultModel, Long> {
}
