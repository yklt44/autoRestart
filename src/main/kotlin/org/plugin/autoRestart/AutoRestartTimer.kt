package org.plugin.autoRestart

import net.kyori.adventure.text.Component
import net.kyori.adventure.text.format.NamedTextColor
import org.bukkit.Bukkit
import org.bukkit.Sound
import org.bukkit.plugin.java.JavaPlugin
import org.bukkit.scheduler.BukkitRunnable
import oshi.SystemInfo

// Timer to check memory use
class AutoRestartTimer(val plugin: JavaPlugin, val minAvailableMemory: Int, val timeLeft: Int) : BukkitRunnable() {
    override fun run() {
        val availableMemory = getMemory()
        if (availableMemory <= minAvailableMemory) {
            plugin.logger.log(java.util.logging.Level.INFO, " $availableMemory / $minAvailableMemory MB")
            this.cancel()
            RestartTimer(timeLeft).runTaskTimer(plugin, 0, 20L)
        }
    }
}

fun getMemory(): Int {
    val memory = SystemInfo().hardware.memory.available
    return (memory / 1048576).toInt()
}

// Timer to restart
class RestartTimer(var timeLeft: Int) : BukkitRunnable() {
    val messageTime = listOf(60, 30, 10, 5, 4, 3, 2, 1)
    override fun run() {
        if (messageTime.contains(timeLeft)) {
            for (i in Bukkit.getOnlinePlayers()) {
                val message = Component.text("服务器将在 ")
                    .append(Component.text(timeLeft.toString(), NamedTextColor.GREEN))
                    .append(Component.text(" 秒后重启"))
                i.sendMessage(message)
                i.playSound(i, Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 1f, 1f)
            }
        }

        if (timeLeft <= 0) {
            this.cancel()
            Bukkit.restart()
        }
        timeLeft -= 1
    }
}