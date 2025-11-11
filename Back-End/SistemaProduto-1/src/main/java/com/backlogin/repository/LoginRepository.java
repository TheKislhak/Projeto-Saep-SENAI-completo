package com.backlogin.repository;

import com.backlogin.entity.Login;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LoginRepository extends JpaRepository<Login, Long>{
	Login findByUsername(String username);

}
