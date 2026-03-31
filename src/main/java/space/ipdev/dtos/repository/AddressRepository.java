package space.ipdev.dtos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import space.ipdev.dtos.model.Address;

@Repository
public interface AddressRepository extends JpaRepository<Address, Long> {
}
