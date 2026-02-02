package org.example;

public class Main {
    public static void main(String[] args) {
        Logger logger = Logger.getInstance();
        logger.info("User Status updated");
        logger.error("User Status update unsuccessful");
        logger.debug("User Status received");
    }
}