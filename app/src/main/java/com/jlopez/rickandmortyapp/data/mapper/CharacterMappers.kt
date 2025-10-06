package com.jlopez.rickandmortyapp.data.mapper

import android.os.Build
import androidx.annotation.RequiresApi
import com.jlopez.rickandmortyapp.data.local.db.CharacterEntity
import com.jlopez.rickandmortyapp.data.remote.dto.CharacterDto
import java.time.Instant

import com.jlopez.rickandmortyapp.domain.model.Character
@RequiresApi(Build.VERSION_CODES.O)
fun CharacterDto.toEntity(now: Long = System.currentTimeMillis()) = CharacterEntity(
    id = id,
    name = name,
    status = status,
    species = species,
    type = type,
    gender = gender,
    originName = origin.name,
    locationName = location.name,
    image = image,
    episodes = episode,
    remote = true,
    createdAt = Instant.parse(created).toEpochMilliOr(now),
    tags = emptyList()
)


@RequiresApi(Build.VERSION_CODES.O)
fun Instant.parse(s: String): Instant = try { Instant.parse(s) } catch (e: Exception) { Instant.now() }
@RequiresApi(Build.VERSION_CODES.O)
fun Instant.toEpochMilliOr(fallback: Long): Long = try { toEpochMilli() } catch (_: Exception) { fallback }


fun CharacterEntity.toDomain() = Character(
    id = id,
    name = name,
    status = status,
    species = species,
    type = type,
    gender = gender,
    originName = originName,
    locationName = locationName,
    image = image,
    episodes = episodes,
    remote = remote,
    createdAt = createdAt,
    tags = tags
)


fun Character.toEntity(now: Long = System.currentTimeMillis()) = CharacterEntity(
    id = id,
    name = name,
    status = status,
    species = species,
    type = type,
    gender = gender,
    originName = originName,
    locationName = locationName,
    image = image,
    episodes = episodes,
    remote = remote,
    createdAt = createdAt.takeIf { it > 0 } ?: now,
    tags = tags
)