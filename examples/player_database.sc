// Player Database - Save and load player data using JSON
save_player(player, coins) -> (
    data = decode_json(file_read('database.json'));
    data:'players':player:'coins' = coins;
    file_write('database.json', encode_json(data));
);