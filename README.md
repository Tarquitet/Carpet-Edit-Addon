# Carpet Edit Addon

![Icon](src/main/resources/assets/carpet-edit-addon/icon.png)

**Carpet Edit Addon** is an extension for [Carpet Mod](https://github.com/gnembon/fabric-carpet) that exposes file and directory manipulation tools directly to Scarpet scripts. 

It allows administrators and developers to read, create, edit, and delete configuration files, logs, or text/JSON databases directly from the game without needing to stop the server.

## ✨ Features

- **Complete File Manipulation (CRUD):** Read, write, append, and delete files.
- **Directory Management:** Automatically create nested directories.
- **Security by Design:** Paths are normalized to prevent accidental escapes from the server directory.
- **Native Scarpet Integration:** Uses Scarpet's built-in `encode_json` and `decode_json` to handle complex databases.
- **Custom Commands:** Register Minecraft commands directly from your scripts.

## 📋 Requirements

- Minecraft 26.4
- [Fabric Loader](https://fabricmc.net/) 0.20.1 or higher
- [Carpet Mod](https://github.com/gnembon/fabric-carpet) (any version for 26.4)

## 🚀 Installation

1. Download the latest `.jar` file from the [Releases](https://github.com/Tarquitet/carpet-edit-addon/releases) section.
2. Place the file in your server's `mods/` folder.
3. Ensure **Carpet** is installed in the same folder.
4. Start the server.

## 🛠️ Usage and Scarpet API

Once installed, the following functions will be available in any Scarpet script (`.sc`):

### File Functions

| Function | Description | Returns |
| :--- | :--- | :--- |
| `file_read(path)` | Reads the full content of a file. | `string` or `null` |
| `file_write(path, content)` | Writes content to a file (overwrites if it exists). Creates parent directories if missing. | `boolean` |
| `file_append(path, content)` | Appends content to the end of a file without deleting previous data. | `boolean` |
| `file_delete(path)` | Deletes a file. | `boolean` |
| `file_exists(path)` | Checks if a file or directory exists. | `boolean` |
| `file_create_dir(path)` | Creates a directory (and its subdirectories if necessary). | `boolean` |

### Example 1: Generate a configuration file
```scarpet
// scripts/setup.sc
__on_server_starts() -> (
    path = 'config/my-mod/config.json';
    if (!file_exists(path),
        file_create_dir('config/my-mod');
        default_data = {'enabled' -> true, 'message' -> 'Hello world'};
        file_write(path, encode_json(default_data));
        print('Initial configuration created.');
    )
);
```

### Example 2: Player Database (JSON)
```scarpet
// Save player coins
data = decode_json(file_read('database.json'));
data:'players':'Tarquitet':'coins' = 500;
file_write('database.json', encode_json(data));
```

### Example 3: Register a custom command
```scarpet
// scripts/backup_config.sc
// Crea un backup automático de un archivo de configuración al iniciar

__on_server_starts() -> (
    original = 'config/important-mod/settings.json';
    backup = 'config/important-mod/settings.backup.json';
    
    if (file_exists(original),
        content = file_read(original);
        file_write(backup, content);
        print(str('Backup creado: %s', backup));
    ,
        print('El archivo original no existe, no se hizo backup.');
    )
);
```

## 📄 License

This project is licensed under the [MIT License](LICENSE).

## 🤝 Credits

Developed by [Tarquitet](https://github.com/Tarquitet). 
Inspired by Minecraft server administration needs and the flexibility of Carpet.