package supplychain.blockchain.delegates;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

@Component("generateHashDelegate")
public class GenerateHashDelegate implements JavaDelegate {

    private final Logger logger = LoggerFactory.getLogger(GenerateHashDelegate.class);

    @Override
    public void execute(DelegateExecution execution) throws Exception {
        logger.info("--- Starting Cryptographic Hash Generation ---");

        // 1. Retrieve the EXACT fields from your Camunda supplierform.form
        String productName = (String) execution.getVariable("productName");
        String batchNumber = (String) execution.getVariable("batchNumber");
        String destination = (String) execution.getVariable("destination");
        String manufacturingDate = (String) execution.getVariable("manufacturingDate");

        // 2. Combine them into a single String to represent the entire shipment manifest
        String combinedManifest = String.format("Product:%s|Batch:%s|Dest:%s|Date:%s",
                productName, batchNumber, destination, manufacturingDate);

        logger.info("Raw Data to Hash: {}", combinedManifest);

        // 3. Generate the SHA-256 Hash
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        byte[] encodedhash = digest.digest(combinedManifest.getBytes(StandardCharsets.UTF_8));

        // 4. Convert the raw bytes into a readable Hexadecimal String
        StringBuilder hexString = new StringBuilder(2 * encodedhash.length);
        for (byte b : encodedhash) {
            String hex = Integer.toHexString(0xff & b);
            if (hex.length() == 1) {
                hexString.append('0');
            }
            hexString.append(hex);
        }

        String finalHash = "0x" + hexString.toString();
        logger.info("Successfully generated SHA-256 Hash: {}", finalHash);

        // 5. Save the combined string AND the hash back into Camunda so other delegates can use them
        execution.setVariable("manifestData", combinedManifest);
        execution.setVariable("documentHash", finalHash);
    }
}