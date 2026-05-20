package supplychain.blockchain.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import supplychain.blockchain.models.ShipmentRecord;

@Repository
public interface ShipmentRecordRepository extends JpaRepository<ShipmentRecord, Long> {

    // Spring Boot automatically writes the SQL query for this method behind the scenes!
    // This will allow you to quickly look up a shipment using its SHA-256 hash later.
    ShipmentRecord findByDocumentHash(String documentHash);

}