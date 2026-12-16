// Backup Config - Auto backup on server start
__on_server_starts() -> (
    original = 'config/important-mod/settings.json';
    backup = 'config/important-mod/settings.backup.json';

    if (file_exists(original),
        content = file_read(original);
        file_write(backup, content);
        print(str('Backup created: %s', backup));
    ,
        print('Original file not found, no backup made.');
    )
);