package com.EndToEnd.automationQA.util;

import org.apache.logging.log4j.LogManager;
import org.testng.log4testng.Logger;

public class LogUtil {
    private static final Logger log = (Logger) LogManager.getLogger(LogUtil.class);

    public static void info(String msg)    { log.info(msg); }
    public static void debug(String msg)   { log.debug(msg); }
    public static void warn(String msg)    { log.warn(msg); }
    public static void error(String msg)   { log.error(msg); }
    public static void fatal(String msg)   { log.fatal(msg); }

    public static void step(String stepDescription) {
        log.info("===> STEP: " + stepDescription);
    }

    public static void pass(String testName) {
        log.info("[PASS] " + testName);
    }

    public static void fail(String testName, String reason) {
        log.error("[FAIL] " + testName + " | Reason: " + reason);
    }
}
