package com.users.user.user_details.repo;

import com.users.user.user_details.model.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepositary extends JpaRepository<Users,Integer> {
}
