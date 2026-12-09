package org.kukankazak.militarygames.common.translation

import kotlin.random.Random

val RANDOM_KEYS_COUNT: Map<String, Int> = mapOf(
  "militarygames.death_messages.killed.by_enemy" to 1,
  "militarygames.death_messages.killed.by_teammate" to 1,
  "militarygames.death_messages.killed.by_neutral" to 1,
  "militarygames.death_messages.killed.by_entity" to 1,
  "militarygames.kill_messages" to 1
)

fun chooseRandomTranslationKey(key: String): String {
  val count = RANDOM_KEYS_COUNT[key] ?: return key
  return key + "." + Random.nextInt(count)
}
