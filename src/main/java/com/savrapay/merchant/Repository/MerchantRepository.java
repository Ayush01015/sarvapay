package com.savrapay.merchant.Repository;

import com.savrapay.merchant.entity.Merchant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

public interface MerchantRepository extends JpaRepository<Merchant, UUID> {

}
