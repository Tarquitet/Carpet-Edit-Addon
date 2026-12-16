# Resource Uploads

Drop your files here and add entries to `resource-index.json`.

## Supported formats
- **Music/Sounds:** `.ogg` (Minecraft requires Ogg Vorbis)
- **Textures:** `.png` (any size, but power-of-2 recommended)
- **Models:** `.json` (block/item models)
- **Scripts:** `.js`, `.mcfunction` (for datapack logic)

## Example workflow
1. Drop `epic_song.ogg` in this folder
2. Add to `resource-index.json`:
   ```json
   {
     "source": "epic_song.ogg",
     "target": "assets/minecraft/sounds/music/game/creative/creative1.ogg",
     "type": "music"
   }