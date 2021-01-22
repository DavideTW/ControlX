package me.davidetw.controlx.bungee.utils;

import me.davidetw.controlx.bungee.ControlXBungee;
import me.davidetw.controlx.bungee.file.FileManager;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.plugin.PluginDescription;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.sql.*;

public class License {

    private final ControlXBungee instance;
    private final FileManager fileManager;

    private Connection licenseConnection;

    public License(ControlXBungee instance, FileManager fileManager) {
        this.instance = instance;
        this.fileManager = fileManager;
    }

    public void checkLicense() {
        String licenza = fileManager.getConfig().getString("license");
        if (licenza == null || licenza.equals("null")) {
            invalidLicense();
            return;
        }
        ProxyServer.getInstance().getConsole().sendMessage(Utils.colorPrefix("Check license in our system..."));
        ProxyServer.getInstance().getScheduler().runAsync(instance, () -> {
            try {
                InetAddress macchina = InetAddress.getLocalHost();
                if (licenseConnection != null && !licenseConnection.isClosed()) {
                    licenseConnection.close();
                }
                Class.forName("com.mysql.jdbc.Driver");
                licenseConnection = DriverManager.getConnection("jdbc:mysql://149.202.223.104:3306/TwProject?autoReconnect=true", "root", "rWKuctz3FW2HX8XmWKwR");
                PreparedStatement statement = licenseConnection.prepareStatement("SELECT * FROM Licenze");
                ResultSet result = statement.executeQuery();
                boolean check = false;
                int contaddress = 0;
                while (result.next()) {
                    if (result.getString("licenza").equals(licenza) && result.getString("plugin").equals(instance.getNome())) {
                        PreparedStatement statement2 = licenseConnection.prepareStatement("SELECT * FROM Indirizzi WHERE licenza_id='" + result.getInt("id") + "'");
                        ResultSet result2 = statement2.executeQuery();
                        while (result2.next()) {
                            contaddress++;
                            if (result2.getString("ip").equals(macchina.toString()) && result2.getBoolean("autorizzato")) {
                                check = true;
                                validLicense();
                            }
                            else if (result2.getString("ip").equals(macchina.toString()) && !result2.getBoolean("autorizzato")) {
                                otherAddress();
                            }
                            else {
                                otherAddress();
                            }
                        }
                        if (contaddress == 0) {
                            licenseConnection.prepareStatement("INSERT INTO Indirizzi (ip, licenza_id, autorizzato) VALUES ('" + macchina + "', '" + result.getInt("id") + "', 'true')").executeUpdate();
                            newAddress(macchina.toString());
                            validLicense();
                            check = true;
                        }
                    }
                }
                if (!check) {
                    invalidLicense();
                }
            } catch (ClassNotFoundException | SQLException | UnknownHostException e) {
                e.printStackTrace();
                invalidLicense();
            }
        });
    }

    public void checkBan() {
        ProxyServer.getInstance().getScheduler().runAsync(instance, () -> {
            try {
                InetAddress macchina = InetAddress.getLocalHost();
                if (licenseConnection != null && !licenseConnection.isClosed()) {
                    licenseConnection.close();
                }
                Class.forName("com.mysql.jdbc.Driver");
                licenseConnection = DriverManager.getConnection("jdbc:mysql://149.202.223.104:3306/TwProject?autoReconnect=true", "root", "rWKuctz3FW2HX8XmWKwR");
                PreparedStatement statement = licenseConnection.prepareStatement("SELECT * FROM Ban");
                ResultSet result = statement.executeQuery();
                while (result.next()) {
                    if (result.getString("ip").equals(macchina.toString())) {
                        invalidLicense();
                    }
                    else if (result.getString("versione").equals(instance.getVersion())) {
                        invalidInfo();
                    }
                }
            } catch (ClassNotFoundException | SQLException | UnknownHostException e) {
                e.printStackTrace();
                invalidLicense();
            }
        });
    }

    public void checkInfo() {
        PluginDescription pdf = instance.getDescription();
        if (!pdf.getVersion().equals(instance.getVersion())) {
            invalidInfo();
        }
        if (!pdf.getName().equals(instance.getNome())) {
            invalidInfo();
        }
    }

    private void invalidInfo() {
        ProxyServer.getInstance().getConsole().sendMessage(Utils.colorConsolePrefix("&cFile is not valid or banned on our system"));
        ProxyServer.getInstance().getConsole().sendMessage(Utils.colorConsolePrefix("&cPlease contact support on our Discord"));
        ProxyServer.getInstance().stop();
    }

    private void newAddress(String address) {
        ProxyServer.getInstance().getConsole().sendMessage(Utils.colorConsolePrefix("&6This is a new address for your license, i'm going to register it"));
        ProxyServer.getInstance().getConsole().sendMessage(Utils.colorConsolePrefix("&6Ip address: " + address));
    }

    private void otherAddress() {
        ProxyServer.getInstance().getConsole().sendMessage(Utils.colorConsolePrefix("&c6Another address is connected to your license or there is an error with your server's address, please"));
        ProxyServer.getInstance().getConsole().sendMessage(Utils.colorConsolePrefix("&ccontact support on our Discord"));
        ProxyServer.getInstance().stop();
    }

    private void validLicense() {
        ProxyServer.getInstance().getConsole().sendMessage(Utils.colorConsolePrefix("&aGreat news, license valid"));
        ProxyServer.getInstance().getConsole().sendMessage(Utils.colorConsolePrefix("&aEnjoy!"));
    }

    private void invalidLicense() {
        ProxyServer.getInstance().getConsole().sendMessage(Utils.colorConsolePrefix("&cLicense is not valid, please put your license in config.yml"));
        ProxyServer.getInstance().getConsole().sendMessage(Utils.colorConsolePrefix("&cIf you don't have a license, contact support on our Discord"));
        ProxyServer.getInstance().stop();
    }
}
