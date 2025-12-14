package com.repana.mcpspring.repository;

import com.repana.mcpspring.entity.SellerAccount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SellerAccountRepo extends JpaRepository<SellerAccount, Integer> {
    List<SellerAccount> findByName(String name);
    List<SellerAccount> findByOwner(String owner);
}
