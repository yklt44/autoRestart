package org.plugin.autoRestart

import net.kyori.adventure.text.Component
import org.bukkit.command.Command
import org.bukkit.command.CommandExecutor
import org.bukkit.command.CommandSender
import org.bukkit.plugin.java.JavaPlugin

object AutoRestartCommand : CommandExecutor{
    lateinit var plugin: JavaPlugin
    override fun onCommand(sender: CommandSender, command: Command, label: String, args: Array<out String>): Boolean {
        if (args.isEmpty()) {return false}
        if (args[0].equals("check", true)) {
            sender.sendMessage(Component.text(getMemory()))
        }
        val interval = args[0].toIntOrNull() ?: return false
        RestartTimer(interval).runTaskTimer(plugin, 0, 20L)
        return true
    }
}