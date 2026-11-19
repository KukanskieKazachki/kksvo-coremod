package org.kukankazak.militarygames.server

import net.minecraft.network.chat.Component
import net.minecraft.server.MinecraftServer
import net.minecraft.world.scores.PlayerTeam
import org.kukankazak.militarygames.common.ChatColor

class SVOTeam {
  private val id: String = "helloworld"
  private var displayName: String = ""
  private var color: ChatColor = ChatColor.WHITE

  private var money: Long = 0
  private var income: Long = 0 // in money per second

  var victoryPoints: Int = 0

  private var payoutInterval: Int = 20 // in MC ticks
  private var ticksBeforeNextPayout: Int = payoutInterval

  var vanillaTeam: PlayerTeam? = null
    private set

  //
  // Creates a new vanilla team. If team was already created, deletes it first
  //
  fun initializeVanillaTeam(mc: MinecraftServer) {
    this.vanillaTeam?.scoreboard?.removePlayerTeam(this.vanillaTeam!!)

    val team = mc.scoreboard.addPlayerTeam(this.id)
    this.vanillaTeam = team

    team.displayName = Component.literal(this.displayName).withStyle(this.color.toChatFormatting())
  }

  fun tick() {
    --this.ticksBeforeNextPayout

    if (this.ticksBeforeNextPayout <= 0) {
      this.money += this.income
      this.ticksBeforeNextPayout = this.payoutInterval
    }
  }
}
