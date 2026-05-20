package supplychain.blockchain.delegates;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import supplychain.blockchain.models.ShipmentRecord;
import supplychain.blockchain.repository.ShipmentRecordRepository;

@Component("saveToDatabaseDelegate")
public class SaveToDatabaseDelegate implements JavaDelegate {

    private final Logger logger = LoggerFactory.getLogger(SaveToDatabaseDelegate.class);

    @Autowired
    private ShipmentRecordRepository repository;

    @Override
    public void execute(DelegateExecution execution) throws Exception {
        logger.info("--- Saving Shipment Record to Local PostgreSQL Database ---");

        // 1. Retrieve all the variables we generated in previous steps
        String manifestData = (String) execution.getVariable("manifestData");
        String documentHash = (String) execution.getVariable("documentHash");
        String blockchainTxHash = (String) execution.getVariable("blockchainTxHash");

        // Let's grab the inspector's decision if it exists, otherwise default to "PENDING"
        String inspectionDecision = (String) execution.getVariable("Inspection Decision");
        String status = (inspectionDecision != null) ? inspectionDecision : "COMMITTED_TO_BLOCKCHAIN";

        // 2. Create a new ShipmentRecord object using our Model
        ShipmentRecord record = new ShipmentRecord(manifestData, documentHash, blockchainTxHash, status);

        // 3. Save it to PostgreSQL!
        repository.save(record);

        logger.info("Successfully saved Shipment Record ID: {} to the database!", record.getId());
    }
}