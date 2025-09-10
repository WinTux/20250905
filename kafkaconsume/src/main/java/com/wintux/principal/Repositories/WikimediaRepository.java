package com.wintux.principal.Repositories;

import com.wintux.principal.Models.RegistroWikimedia;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WikimediaRepository extends JpaRepository<RegistroWikimedia, Long> {
}
