package me.davidetw.controlx.common.proxy.license;

import me.davidetw.controlx.common.plugin.description.ControlXPluginDescription;
import me.davidetw.controlx.common.proxy.config.ProxyConfig;
import me.davidetw.controlx.common.proxy.control.ProxyControlManager;
import me.davidetw.controlx.common.proxy.database.MySQLDatabase;
import me.davidetw.controlx.common.proxy.plugin.ProxyControlXPlugin;
import me.davidetw.controlx.common.proxy.plugin.bootstrap.ProxyControlXBootstrap;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.logging.Logger;

public final class License {

    private final ProxyControlXPlugin plugin;
    private final Logger logger;

    public License(ProxyControlXPlugin plugin) {
        this.plugin = plugin;
        this.logger = plugin.getBoostrap().getPluginLogger();
    }

    public boolean checkLicense() {
        logger.info("");
        logger.info("Checking license in our system...");

        String license = ProxyConfig.LICENSE.getValue();

        if (license == null || license.equals("your-license")) {
            invalidLicense();
            return false;
        }

        license = license.replaceAll(" ", "");

        switch (requestServer(license)) {
            case "LICENSE_VALID":
                validLicense();
                plugin.setDatabase(new MySQLDatabase(plugin.getBoostrap()));
                return true;
            case "ADDRESS_NOT_AUTHORIZED":
                otherAddress();
                return false;
            case "VERSION_BANNED":
            case "ADDRESS_BANNED":
                invalidInfo();
                return false;
            default:
                invalidLicense();
                return false;
        }

    }

    public boolean checkInfo() {
        ProxyControlXBootstrap boostrap = plugin.getBoostrap();
        boolean equals = boostrap.getInternalDescription().equals(boostrap.getControlXDescription());

        if (equals) {
             plugin.setControlManager(new ProxyControlManager(plugin));
        }

        return equals;
    }

    private String requestServer(String license) {
        ControlXPluginDescription description = plugin.getBoostrap().getInternalDescription();

        try {
            URL url = new URL("http://license.tw-project.it/license.php");

            HttpURLConnection con = (HttpURLConnection) url.openConnection();

            con.setRequestMethod("POST");
            con.setDoOutput(true);
            con.setRequestProperty("User-Agent", "Mozilla/5.0");

            con.getOutputStream().write(String
                    .format(
                            "license=%s&plugin=%s&version=%s",
                            license,
                            description.getName(),
                            description.getVersion()
                    )
                    .getBytes(StandardCharsets.UTF_8)
            );

            try (BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()))) {

                String inputLine = "";
                StringBuilder response = new StringBuilder();

                while (inputLine != null) {
                    response.append(inputLine);
                    inputLine = in.readLine();
                }
                return response.toString();
            }

        } catch (IOException e) {
            return "";
        }
    }

    private void invalidInfo() {
        logger.severe("File is not valid or banned on our system");
        logger.severe("Please contact support on our Discord: discord.tw-project.it");
        logger.info("");
    }

    private void otherAddress() {
        logger.severe("Another address is connected to your license or there is an error with your server's address");
        logger.severe("Please contact support on our Discord: discord.tw-project.it");
        logger.info("");
    }

    private void validLicense() {
        logger.info("Great news, license valid");
        logger.info("Enjoy!");
        logger.info("");
    }

    private void invalidLicense() {
        logger.severe("License is not valid, please put your license in config.yml");
        logger.severe("If you don't have a license, contact support on our Discord: discord.tw-project.it");
        logger.info("");
    }

}