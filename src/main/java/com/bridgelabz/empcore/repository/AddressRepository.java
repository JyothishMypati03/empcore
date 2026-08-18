package com.bridgelabz.empcore.repository;

import com.bridgelabz.empcore.entity.Address;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AddressRepository extends JpaRepository<Address, Long> {
}