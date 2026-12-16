// Config Setup - Creates initial configuration on server start
__on_server_starts() -> (
    path = 'config/my-mod/config.json';
    if (!file_exists(path),
        file_create_dir('config/my-mod');
        default_data = {'enabled' -> true, 'message' -> 'Hello world'};
        file_write(path, encode_json(default_data));
        print('Initial configuration created.');
    )
);