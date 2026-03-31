package space.ipdev.dtos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import space.ipdev.dtos.model.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
}
