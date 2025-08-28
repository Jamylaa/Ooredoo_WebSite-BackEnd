package tn.ooredoo.gestionuser.repository;

import tn.ooredoo.gestionuser.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    
    Optional<User> findByEmail(String email);
    Optional<User> findByUsername(String username);
    Optional<User> findByCin(Integer cin);
    Optional<User> findById(Long idUser);

    List<User> findByIsAdmin(Boolean isAdmin);
    List<User> findByIsPartner(Boolean isPartner);
    List<User> findByRole_Name(String name); // ex: findByRole_Name("CHEF_ZONE")
}