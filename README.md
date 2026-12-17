# BeePack

> **Archived project** — An early work-in-progress custom Minecraft 1.8.8 PvP client built on MCP and OptiFine, originally created around February 2021. Kept here for archival and reference purposes; no longer maintained.

## Overview

BeePack is a lightweight Minecraft 1.8.8 client modification inspired by Polish PvP packs (such as BlazingPack). It bundles OptiFine with a custom `beepack` package providing HUD modules, cosmetics, remote version/blacklist checks, and server handshake support.

## Features

- **In-Game HUD (`beepack/modules/`, `beepack/gui/GuiInGameNew.java`)**
  - **Keystrokes** (`W`, `A`, `S`, `D` key press indicator)
  - **FPS Counter**
  - **Player Model Overlay** (`beepack/modules/ModelPlayer.java`)
- **Settings Menu (`beepack/nakladka/BAUI.java`)**
  - Press `G` in-game to open the overlay GUI and toggle modules (Keystrokes, FPS)
- **Cosmetics (`beepack/WingsCosmetic.java`, `beepack/managers/UtilsManager.java`)**
  - 3D player wings renderer with remote player-to-wing ID lookup
- **Client Verification & Updates (`beepack/managers/`, `beepack/gui/`)**
  - **Updater** (`UpdaterManager`, `UpdaterGui`) — checks remote version on startup and displays an update notice if outdated
  - **Blacklist** (`BlacklistManager`, `BlacklistGui`) — blocks blacklisted usernames on startup with reason and admin info
  - **Server Handshake** (`ServersManager`) — sends a custom payload packet (`C17PacketCustomPayload` on channel `833|P4CK`) when joining whitelisted servers
- **Configuration (`beepack/utils/Configuration.java`, `beepack/managers/ConfigManager.java`)**
  - Persists module toggles in `%APPDATA%\.beepack\config.beepack`
- **Client Tweaks (`net/minecraft/client/Minecraft.java`)**
  - Custom window title (`BeePack`)
  - Masks the Minecraft session ID in logs with a security warning
  - Windows-only startup OS check

## Project Structure

```text
├── beepack/            # Custom BeePack client code
│   ├── enums/          # Auth, cosmetic, and key color enums
│   ├── gui/            # Blacklist, updater, and custom in-game HUD screens
│   ├── managers/       # Config, blacklist, updater, server, and cosmetic managers
│   ├── modules/        # HUD modules (FPS, Keystrokes, ModelPlayer)
│   ├── nakladka/       # In-game overlay settings GUI (BAUI)
│   ├── servers/        # Server entry model
│   ├── updater/        # Version pair model
│   ├── users/          # Blacklist user model
│   └── utils/          # Config I/O, rendering, keybind helper, timers, color utils
├── net/minecraft/      # MCP 1.8.8 client sources with BeePack hooks
├── optfine/            # Bundled OptiFine sources
└── Start.java          # MCP development launcher entry point
```

## Notes

- This repository contains raw MCP + OptiFine source files and does not include a standalone Gradle/Maven build configuration; it was originally developed in a local MCP workspace.
- External API endpoints used by the updater, blacklist, server list, and wings loader have been replaced with placeholder URLs (`example.com`).
