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

### 📚 Examples

Check the [examples/](examples/) folder for ready-to-use scripts covering:
- Configuration file generation
- Player databases with JSON
- Automatic backups
- External server config editing

### 📋 Supported Formats

Works with **any text-based file**: `.json`, `.yml`, `.js`, `.lua`, `.py`, `.html`, `.php`, `.csv`, `.txt`, `.log`, and more.

Binary files (`.jar`, `.png`, `.db`, `.zip`) are **not supported** and may be corrupted if modified.

## 🗺️ Roadmap & Feature Status

Here is the current status of the features. You can track progress and suggest new ideas in the [GitHub Issues](https://github.com/Tarquitet/Carpet-Edit-Addon/issues) section.

| Feature / Function | Description | Status |
| :--- | :--- | :---: |
| `file_read` | Reads the full content of a file. | ✅ Done |
| `file_write` | Writes/overwrites content to a file. | ✅ Done |
| `file_append` | Appends content to the end of a file. | ✅ Done |
| `file_delete` | Deletes a file. | ✅ Done |
| `file_exists` | Checks if a file or directory exists. | ✅ Done |
| `file_create_dir` | Creates nested directories. | ✅ Done |
| `file_list` | Lists files and directories in a path. | 📅 Planned |
| `file_copy` | Copies a file to a new location. | 💡 Idea |
| `file_move` | Moves or renames a file. | 💡 Idea |
| `file_is_dir` | Checks if a path is a directory. | 💡 Idea |
| `file_lines` | Reads a file and returns a list of strings (line by line). | 💡 Idea |
| `decode_yaml` / `encode_yaml` | Native support for YAML files (`.yml`). | 💡 Idea |
| SQLite Support | Real database integration (`.db`). | 💡 Idea |
| Security Sandbox | Restrict Scarpet file access to specific allowed folders. | 💡 Idea |
| File Locking | Prevents concurrent script edits on the same file. | 💡 Idea |
| File Watcher | Triggers Scarpet events when a file is changed externally. | 💡 Idea |

---

## 📄 License

This project is licensed under the [MIT License](LICENSE).

## 🤝 Credits

Developed by [Tarquitet](https://github.com/Tarquitet). 
Inspired by Minecraft server administration needs and the flexibility of Carpet.