package org.kukankazak.militarygames.server.commands

import com.mojang.brigadier.CommandDispatcher
import net.minecraft.commands.CommandSourceStack
import net.minecraft.commands.Commands
import net.minecraft.commands.arguments.EntityArgument
import net.minecraft.network.chat.Component
import net.minecraft.server.level.ServerPlayer
import org.kukankazak.militarygames.TheMod
import org.kukankazak.militarygames.common.TeamSide
import org.kukankazak.militarygames.network.NetworkController
import org.kukankazak.militarygames.network.packets.s2c.ShopOpenS2CPacket
import org.kukankazak.militarygames.server.ServerMod

object MainCommand {
  fun register(dispatcher: CommandDispatcher<CommandSourceStack>) {
    val cmd =
      Commands.literal("kkmg")
        .then(Commands.literal("set_player_team")
          .requires { it.hasPermission(2) }
          .then(Commands.argument("player", EntityArgument.player())
            .then(Commands.literal("offense")
              .executes { setPlayerTeam(it.source, EntityArgument.getPlayer(it, "player"), TeamSide.OFFENSE) })
            .then(Commands.literal("defense")
              .executes { setPlayerTeam(it.source, EntityArgument.getPlayer(it, "player"), TeamSide.DEFENSE) })
          )
        )
        .then(Commands.literal("start_game")
          .requires { it.hasPermission(2) }
          .executes { startGame(it.source) })
        .then(Commands.literal("open_shop").executes { openShop(it.source) })

    dispatcher.register(cmd)
  }

  private fun setPlayerTeam(source: CommandSourceStack, player: ServerPlayer, teamSide: TeamSide): Int {
    val server = source.server
    val scoreboard = server.scoreboard

    val game = ServerMod.theGame ?: TODO()
    val team = game.getTeamBySide(teamSide)

    scoreboard.addPlayerToTeam(player.scoreboardName, team.getVanillaTeam())
    game.syncTeamDataWithPlayer(player)

    source.sendSuccess({
      Component.literal(String.format("Successfully added %s to the team %s", player.scoreboardName, team.displayName))
    }, true)
    return 0
  }

  private fun startGame(source: CommandSourceStack): Int {
    try {
      ServerMod.theGame?.startGame()
    }
    catch (error: Throwable) {
      TheMod.LOGGER.error("Failed to start the game")
      TheMod.LOGGER.error(error)
      throw error
    }
    source.sendSuccess({ Component.literal("Hello, world!") }, true)
    return 0
  }

  private fun openShop(source: CommandSourceStack): Int {
    val player = source.player
    val teamSide = if (player != null) { ServerMod.theGame?.getPlayersTeam(player)?.teamSide } else { null }

    if (player != null && teamSide != null) {
      NetworkController.sendPacketToPlayer(player, ShopOpenS2CPacket(teamSide))
    }
    else {
      source.sendFailure(Component.literal("You're not a player"))
    }

    return 0
  }
}
