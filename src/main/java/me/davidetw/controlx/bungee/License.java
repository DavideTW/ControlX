package me.davidetw.controlx.bungee;

import me.davidetw.controlx.bungee.file.FileManager;
import me.davidetw.controlx.bungee.utils.Utils;
import net.md_5.bungee.api.plugin.PluginDescription;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public class License {

    private final ControlXBungee instance;
    private final FileManager fileManager;

    public License(ControlXBungee instance) {
        this.instance = instance;
        this.fileManager = instance.getFileManager();
    }

    public boolean checkLicense() {
        String licenza = fileManager.getConfig().getString("license");
        if (licenza == null) {
            invalidLicense();
            return false;
        }
        if (licenza.equals("null")) {
            invalidLicense();
            return false;
        }
        licenza = licenza.replaceAll(" ", "");
        instance.getProxy().getConsole().sendMessage((Utils.colorConsoleInternal("Checking license in our system...")));
        try {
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
        } catch (IOException e) {
            invalidLicense();
            e.printStackTrace();
            return false;
        }
    }

    public boolean checkInfo() {
        PluginDescription pdf = instance.getDescription();
        if (!pdf.getVersion().equals(instance.getVersion())) {
            invalidInfo();
            return false;
        }
        if (!pdf.getName().equals(instance.getNome())) {
            invalidInfo();
            return false;
        }
        return true;
    }

    private String requestServer(String licenza) throws IOException {
        URL url = new URL("http://license.tw-project.it/license.php");
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("POST");
        con.setDoOutput(true);
        con.setRequestProperty("User-Agent", "Mozilla/5.0");
        con.getOutputStream()
                .write(("license="+ licenza + "&plugin=" + instance.getNome() + "&version=" + instance.getVersion())
                        .getBytes(StandardCharsets.UTF_8));
        try (BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()))) {
            String inputLine;
            StringBuilder response = new StringBuilder();
            while ((inputLine = in.readLine()) != null) {
                response.append(inputLine);
            }
            return response.toString();
        }
    }

    private void invalidInfo() {
        instance.getProxy().getConsole().sendMessage((Utils.colorConsoleInternal("&cFile is not valid or banned on our system")));
        instance.getProxy().getConsole().sendMessage((Utils.colorConsoleInternal("&cPlease contact support on our Discord")));
    }


    private void otherAddress() {
        instance.getProxy().getConsole().sendMessage((Utils.colorConsoleInternal("&cAnother address is connected to your license or there is an error with your server's address")));
        instance.getProxy().getConsole().sendMessage((Utils.colorConsoleInternal("&cPlease contact support on our Discord")));
    }

    private void validLicense() {
        instance.getProxy().getConsole().sendMessage((Utils.colorConsoleInternal("&aGreat news, license valid")));
        instance.getProxy().getConsole().sendMessage((Utils.colorConsoleInternal("&aEnjoy!")));
    }

    private void invalidLicense() {
        instance.getProxy().getConsole().sendMessage((Utils.colorConsoleInternal("&cLicense is not valid, please put your license in config.yml")));
        instance.getProxy().getConsole().sendMessage((Utils.colorConsoleInternal("&cIf you don't have a license, contact support on our Discord")));
    }
}
