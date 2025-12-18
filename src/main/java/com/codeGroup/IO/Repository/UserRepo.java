package com.codeGroup.IO.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.codeGroup.IO.Entity.User;

public interface UserRepo  extends JpaRepository<User, Long>{

}
