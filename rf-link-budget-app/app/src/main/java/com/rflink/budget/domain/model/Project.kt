package com.rflink.budget.domain.model

import kotlinx.serialization.Serializable
import java.util.UUID

@Serializable
data class Project(
    val id: String = UUID.randomUUID().toString(),
    val name: String,
    val description: String = "",
    val frequencyBand: FrequencyBand = FrequencyBand.S_BAND,
    val uplink: LinkConfig = LinkConfig(TransmitterParams(), ReceiverParams(), PathParams()),
    val downlink: LinkConfig = LinkConfig(TransmitterParams(), ReceiverParams(), PathParams()),
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis(),
    val isFavorite: Boolean = false,
    val tags: List<String> = emptyList()
)
