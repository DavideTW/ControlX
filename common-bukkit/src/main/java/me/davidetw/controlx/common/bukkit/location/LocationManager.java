package me.davidetw.controlx.common.bukkit.location;

import java.util.Optional;

public interface LocationManager {

    Optional<ControlLocation> getFirstLocationFree();

    Optional<ControlLocation> getPlayerLocation(String playerName);

}
