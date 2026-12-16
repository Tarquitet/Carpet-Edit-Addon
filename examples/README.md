# Carpet Edit Addon - Examples

This folder contains practical examples of how to use the addon's functions in real scenarios.

## How to use

1. Copy any `.sc` file to your server's `scripts/` folder.
2. Load it in-game: `/script load <filename>`
3. The script will run automatically or via commands.

## Examples

### Core Examples
| File | Description |
|---|---|
| `config_setup.sc` | Creates initial config on server start |
| `player_database.sc` | Save/load player data with JSON |
| `backup_config.sc` | Auto backup configuration files |
| `web_server_config.sc` | Edit external server configs |

### Advanced Examples
| File | Description |
|---|---|
| `bluemap_banners.sc` | Syncs vanilla banner interactions with BlueMap markers |
| `resource_pack_manager.sc` | Builds datapacks/resourcepacks from uploaded files |
| `log_reader.sc` | Read server logs from in-game |
| `config_editor.sc` | Edit other mods' configs from the game |
| `chat_logger.sc` | Save chat to log files with timestamps |
| `dynamic_datapack.sc` | Generate datapack functions dynamically |

## Supported formats

All text-based formats: `.json`, `.yml`, `.js`, `.lua`, `.py`, `.html`, `.php`, `.csv`, `.txt`, `.log`, `.mcfunction`, etc.

Binary files (`.jar`, `.png`, `.db`, `.zip`) are **not supported** and may be corrupted if modified.

## Notes

- Adjust file paths in each script to match your server's structure.
- Some examples require operator permissions (`ops`).
- Test scripts in a development environment before using in production.