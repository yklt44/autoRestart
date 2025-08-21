package org.plugin.autoRestart

import org.bukkit.plugin.java.JavaPlugin
import java.lang.management.ManagementFactory
import com.sun.management.OperatingSystemMXBean

class AutoRestart : JavaPlugin() {

    override fun onEnable() {
        saveDefaultConfig()
        val timer = AutoRestartTimer(
            this,
            config.getInt("minAvailableMemory"),
            config.getInt("timeLeft")
        ).runTaskTimer(this, 0, 20 * 60L)
        AutoRestartCommand.plugin = this
        server.getPluginCommand("autorestart")!!.setExecutor(AutoRestartCommand)
    }

    override fun onDisable() {
        // Plugin shutdown logic
    }
}
