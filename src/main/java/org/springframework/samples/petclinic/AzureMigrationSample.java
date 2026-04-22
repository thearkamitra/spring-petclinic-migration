package org.springframework.samples.petclinic;

import com.azure.core.credential.KeyCredential;
import com.azure.core.http.HttpClient;
import com.azure.core.http.HttpHeaderName;
import com.azure.core.http.HttpPipeline;
import com.azure.core.http.policy.HttpPipelinePolicy;
import com.azure.core.http.policy.KeyCredentialPolicy;
import com.azure.core.util.Configuration;
import com.azure.core.util.logging.ClientLogger;
import com.azure.core.exception.HttpResponseException;

public class AzureMigrationSample {
    private static final ClientLogger logger = new ClientLogger(AzureMigrationSample.class);

    public void demonstrateV1Usage() {
        HttpHeaderName headerName = HttpHeaderName.fromString("Custom-Header");
        KeyCredential credential = new KeyCredential("my-key");
        Configuration config = Configuration.getGlobalConfiguration();
        
        logger.info("Using V1 components: {}, {}", headerName, credential);
    }
    
    public void handleError(HttpResponseException e) {
        logger.error("Error occurred", e);
    }
}
