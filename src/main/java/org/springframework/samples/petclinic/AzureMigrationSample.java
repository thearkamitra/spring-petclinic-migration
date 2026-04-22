package org.springframework.samples.petclinic;

import io.clientcore.core.credential.KeyCredential;
import io.clientcore.core.http.exception.HttpResponseException;
import io.clientcore.core.http.models.HttpHeaderName;
import io.clientcore.core.util.ClientLogger;
import io.clientcore.core.util.configuration.Configuration;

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
