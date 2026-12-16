package org.tarquitet.carpetedit.script;

import carpet.script.annotation.ScarpetFunction;
import carpet.script.value.StringValue;
import carpet.script.value.Value;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.file.*;

public class FileFunctions {
    private static final Logger LOGGER = LoggerFactory.getLogger("CarpetEditAddon");

    @ScarpetFunction
    public Value file_read(String path) {
        try {
            Path filePath = Path.of(path).toAbsolutePath().normalize();
            if (Files.exists(filePath)) return StringValue.of(Files.readString(filePath));
            return Value.NULL;
        } catch (Exception e) {
            LOGGER.error("Error reading file: {}", path, e);
            return Value.NULL;
        }
    }

    @ScarpetFunction
    public boolean file_write(String path, String content) {
        try {
            Path filePath = Path.of(path).toAbsolutePath().normalize();
            Files.createDirectories(filePath.getParent());
            Files.writeString(filePath, content);
            return true;
        } catch (Exception e) {
            LOGGER.error("Error writing file: {}", path, e);
            return false;
        }
    }

    @ScarpetFunction
    public boolean file_append(String path, String content) {
        try {
            Path filePath = Path.of(path).toAbsolutePath().normalize();
            Files.createDirectories(filePath.getParent());
            Files.writeString(filePath, content, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
            return true;
        } catch (Exception e) {
            LOGGER.error("Error appending file: {}", path, e);
            return false;
        }
    }

    @ScarpetFunction
    public boolean file_delete(String path) {
        try {
            Path filePath = Path.of(path).toAbsolutePath().normalize();
            return Files.deleteIfExists(filePath);
        } catch (Exception e) {
            LOGGER.error("Error deleting file: {}", path, e);
            return false;
        }
    }

    @ScarpetFunction
    public boolean file_exists(String path) {
        Path filePath = Path.of(path).toAbsolutePath().normalize();
        return Files.exists(filePath);
    }

    @ScarpetFunction
    public boolean file_create_dir(String path) {
        try {
            Files.createDirectories(Path.of(path).toAbsolutePath().normalize());
            return true;
        } catch (Exception e) {
            LOGGER.error("Error creating directory: {}", path, e);
            return false;
        }
    }
}