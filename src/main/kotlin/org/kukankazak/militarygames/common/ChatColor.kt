package org.kukankazak.militarygames.common

import net.minecraft.ChatFormatting

enum class ChatColor {
  BLACK,
  DARK_BLUE,
  DARK_GREEN,
  DARK_AQUA,
  DARK_RED,
  DARK_PURPLE,
  GOLD,
  GRAY,
  DARK_GRAY,
  BLUE,
  GREEN,
  AQUA,
  RED,
  LIGHT_PURPLE,
  YELLOW,
  WHITE;

  fun toChatFormatting(): ChatFormatting {
    return when(this) {
      BLACK -> ChatFormatting.BLACK
      DARK_BLUE -> ChatFormatting.DARK_BLUE
      DARK_GREEN -> ChatFormatting.DARK_GREEN
      DARK_AQUA -> ChatFormatting.DARK_AQUA
      DARK_RED -> ChatFormatting.DARK_RED
      DARK_PURPLE -> ChatFormatting.DARK_PURPLE
      GOLD -> ChatFormatting.GOLD
      GRAY -> ChatFormatting.GRAY
      DARK_GRAY -> ChatFormatting.DARK_GRAY
      BLUE -> ChatFormatting.BLUE
      GREEN -> ChatFormatting.GREEN
      AQUA -> ChatFormatting.AQUA
      RED -> ChatFormatting.RED
      LIGHT_PURPLE -> ChatFormatting.LIGHT_PURPLE
      YELLOW -> ChatFormatting.YELLOW
      WHITE -> ChatFormatting.WHITE
    }
  }
}
