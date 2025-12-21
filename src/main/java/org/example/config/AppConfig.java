package org.example.config;

import org.example.exception.ConfigNotFoundException;
import org.yaml.snakeyaml.Yaml;

import java.io.InputStream;

/**
 * TODO Class Description
 *
 * @author Alexey Voynov
 * @since 14.12.2025
 */
public class AppConfig {

    private static final String CONFIG_FILE_NAME = "application.yml";
    private final int pageSize;

    public AppConfig() {
        Yaml yaml = new Yaml();
        InputStream inputStream = AppConfig.class
                .getClassLoader()
                .getResourceAsStream(CONFIG_FILE_NAME);
        if (inputStream == null) {
            throw new ConfigNotFoundException(CONFIG_FILE_NAME);
        }

        String configStr = yaml.load(inputStream);
        pageSize = Integer.parseInt(configStr.split("=")[1]);
    }

    public int getpageSize() {
        return pageSize;
    }

}
