package me.davidetw.controlx.common.platform.proxy.license;

import me.davidetw.controlx.common.platform.proxy.config.ProxyLanguage;
import me.davidetw.controlx.common.plugin.ControlXPlugin;
import me.davidetw.controlx.common.plugin.bootstrap.ControlXBoostrap;
import me.davidetw.controlx.common.plugin.description.ControlXPluginDescription;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public final class License {

    private final ControlXBoostrap boostrap;

    public License(ControlXPlugin plugin) {
        boostrap = plugin.getBoostrap();
    }

    public boolean checkLicense() {
        String licenza = ProxyLanguage.LICENSE.getValue(); // TODO:
        if (licenza == null) {
            invalidLicense();
            return false;
        }
        if (licenza.equals("null")) {
            invalidLicense();
            return false;
        }
        licenza = licenza.replaceAll(" ", "");
        boostrap.sendConsoleMessage("&aChecking license in our system...");
        switch (requestServer(licenza)) {
            case "LICENSE_VALID": {
                validLicense();
                return true;
            }
            case "ADDRESS_NOT_AUTHORIZED": {
                otherAddress();
                return false;
            }
            case "VERSION_BANNED":
            case "ADDRESS_BANNED": {
                invalidInfo();
                return false;
            }
            default: {
                invalidLicense();
                return false;
            }
        }
    }

    public boolean checkInfo() {
        return boostrap.getInternalDescription().equals(boostrap.getDescription());
    }

    private String requestServer(String license) {
        ControlXPluginDescription description = boostrap.getInternalDescription();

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
        boostrap.sendConsoleMessage("&cFile is not valid or banned on our system");
        boostrap.sendConsoleMessage("&cPlease contact support on our Discord");
    }

    private void otherAddress() {
        boostrap.sendConsoleMessage("&cAnother address is connected to your license or there is an error with your server's address");
        boostrap.sendConsoleMessage("&cPlease contact support on our Discord");
    }

    private void validLicense() {
        boostrap.sendConsoleMessage("&aGreat news, license valid");
        boostrap.sendConsoleMessage("&aEnjoy!");
    }

    private void invalidLicense() {
        boostrap.sendConsoleMessage("&cLicense is not valid, please put your license in config.yml");
        boostrap.sendConsoleMessage("&cIf you don't have a license, contact support on our Discord");
    }

}