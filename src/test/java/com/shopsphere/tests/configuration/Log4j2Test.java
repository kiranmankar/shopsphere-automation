
package com.shopsphere.tests.configuration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.Test;

public class Log4j2Test {

    private static final Logger logger =
            LogManager.getLogger(Log4j2Test.class);

    @Test
    public void verifyLoggingConfiguration() {

        logger.trace("TRACE: Logging verification started");
        logger.debug("DEBUG: ShopSphere framework initialized");
        logger.info("INFO: Log4j2 is working successfully");
        logger.warn("WARN: Sample warning message");
        logger.error("ERROR: Sample error message");

    }
}
