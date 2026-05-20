package supplychain.blockchain.delegates;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import supplychain.blockchain.services.EthereumService;

// IMPORTANT: This name now matches ${blockchainCommitDelegate} in your Camunda Modeler exactly!
@Component("blockchainCommitDelegate")
public class CommitToBlockchainDelegate implements JavaDelegate {

    private final Logger logger = LoggerFactory.getLogger(CommitToBlockchainDelegate.class);

    @Autowired
    private EthereumService ethereumService;

    @Override
    public void execute(DelegateExecution execution) throws Exception {
        logger.info("--- Starting Blockchain Commitment ---");

        String documentHash = (String) execution.getVariable("documentHash");

        if (documentHash == null) {
            throw new RuntimeException("Error: No document hash found to commit to the blockchain!");
        }

        logger.info("Preparing to commit hash: {}", documentHash);

        try {
            // Pass the hash to the EthereumService
            String txHash = ethereumService.storeHashOnBlockchain(documentHash);

            logger.info("Blockchain transaction successful! Tx Hash: {}", txHash);

            // Save the Transaction Hash back to Camunda variables
            execution.setVariable("blockchainTxHash", txHash);

        } catch (Exception e) {
            logger.error("Failed to commit to the blockchain.", e);
            throw e;
        }
    }
}