# Minecraft-ELO

Custom Minecraft rating and ranking plugin from the 2017 network era, based on an idea formed in 2015. The project tracks player ranking data, exposes ranking commands, and stores player stats through a MySQL-backed API layer.

## What It Does

- Maintains player rating, grade, and ranking data for competitive Minecraft gameplay.
- Provides commands for checking grades, legacy ranking information, and ranking state.
- Hooks join, quit, and ranking-related events into the rating storage flow.
- Uses a storage/API layer for MySQL-backed stats and ranking persistence.

## Repository Layout

- `src/API/` - MySQL, storage, stats, and grade helpers.
- `src/Commands/` - command handlers for grade and ranking views.
- `src/Events/` - player lifecycle and ranking event listeners.
- `src/dev/tjxjnoobie/ranking/` - plugin entry point.

## Tech Stack

- Java
- Bukkit/Spigot-style plugin APIs
- MySQL-backed player stat storage

## Status

Archived historical project. This repo is best treated as an early competitive-rating implementation for Minecraft networks.
