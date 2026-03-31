package space.ipdev.dtos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import space.ipdev.dtos.model.Client;

@Repository
public interface ClientRepository extends JpaRepository<Client, Long> {
}
