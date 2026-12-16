// Web Server Config - Edit external server configuration
path = 'web-server/config.json';

if (file_exists(path),
    config = decode_json(file_read(path));
    config:'server':'port' = 8080;
    file_write(path, encode_json(config));
    print('Web config updated to port 8080');
,
    print('Web config file not found');
)