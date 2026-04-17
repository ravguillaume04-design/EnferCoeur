package enferplugins.enfercoeur;

import org.bukkit.plugin.java.JavaPlugin;

public class EnferCoeurPlugin extends JavaPlugin {

    @Override
    public void onEnable() {
        getLogger().info("EnferCoeur v" + getDescription().getVersion() + " activé.");
    }

    @Override
    public void onDisable() {
        getLogger().info("EnferCoeur désactivé.");
    }
}
