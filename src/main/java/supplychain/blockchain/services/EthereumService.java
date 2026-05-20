package supplychain.blockchain.services;

import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.web3j.crypto.Credentials;
import org.web3j.protocol.Web3j;
import org.web3j.protocol.core.methods.response.TransactionReceipt;
import org.web3j.protocol.http.HttpService;
import org.web3j.tx.gas.DefaultGasProvider;

@Service
public class EthereumService {

    private final Logger logger = LoggerFactory.getLogger(EthereumService.class);

    @Value("${blockchain.node.url}")
    private String nodeUrl;

    @Value("${blockchain.wallet.private-key}")
    private String privateKey;

    @Value("${blockchain.contract.address}")
    private String contractAddress;

    private Web3j web3j;
    private Credentials credentials;

    // This method runs automatically when Spring Boot starts up
    @PostConstruct
    public void init() {
        logger.info("Initializing Web3j connection to node: {}", nodeUrl);
        this.web3j = Web3j.build(new HttpService(nodeUrl));
        this.credentials = Credentials.create(privateKey);

        try {
            String clientVersion = web3j.web3ClientVersion().send().getWeb3ClientVersion();
            logger.info("Connected to Ethereum node: {}", clientVersion);
        } catch (Exception e) {
            logger.error("Failed to connect to Ethereum node! Is Ganache running?", e);
        }
    }

    /**
     * Sends the document hash to the Smart Contract
     * @param documentHash The SHA-256 hash of the manifest
     * @return The Blockchain Transaction Hash (Receipt)
     */
    public String storeHashOnBlockchain(String documentHash) throws Exception {
        logger.info("Preparing to send transaction to smart contract...");

        /* * ⚠️ NOTE: To uncomment the code below, you must first generate the
         * 'SupplyChainContract' Java wrapper class using the Web3j CLI!
         */

        /*
        SupplyChainContract contract = SupplyChainContract.load(
                contractAddress,
                web3j,
                credentials,
                new DefaultGasProvider()
        );

        // Call the smart contract function (e.g., storeHash)
        TransactionReceipt receipt = contract.storeHash(documentHash).send();

        String txHash = receipt.getTransactionHash();
        logger.info("Successfully stored hash on blockchain! TxHash: {}", txHash);

        return txHash;
        */

        // ---------------------------------------------------------
        // SIMULATED RETURN (Remove this once you have your wrapper!)
        // ---------------------------------------------------------
        logger.warn("Simulating blockchain transaction. Generate the Smart Contract wrapper to make this real!");
        return "0x" + java.util.UUID.randomUUID().toString().replace("-", "");
    }
}