package org.tarquitet.carpetedit;

import carpet.CarpetExtension;
import carpet.CarpetServer;
import carpet.script.annotation.AnnotationParser;
import net.fabricmc.api.DedicatedServerModInitializer;
import org.tarquitet.carpetedit.config.DataManager;
import org.tarquitet.carpetedit.script.FileFunctions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CarpetEditAddon implements DedicatedServerModInitializer, CarpetExtension {
    public static final Logger LOGGER = LoggerFactory.getLogger("CarpetEditAddon");

    @Override
    public void onInitializeServer() {
        LOGGER.info("Carpet Edit Addon initializing...");
        DataManager.load();
        CarpetServer.manageExtension(this);
    }

    @Override
    public void onGameStarted() {
        LOGGER.info("Registering Scarpet functions...");
        AnnotationParser.parseFunctionClass(FileFunctions.class);
        LOGGER.info("Carpet Edit Addon ready!");
    }

    @Override
    public String version() {
        return "1.0.0";
    }
}