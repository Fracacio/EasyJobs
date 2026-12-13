package br.com.allyson.easyjobs.repository;

import br.com.allyson.easyjobs.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long>{
}
