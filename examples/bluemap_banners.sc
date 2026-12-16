// BlueMap Banners - Intercepts vanilla map-banner interaction to sync with BlueMap
// When a player right-clicks a banner with a map, this script reads the banner data
// and writes it directly to the BlueMap map-config file.
// REMEBER THIS IS ONLY EXPERIMENTAL

// Configuration
__banner_config() -> (
    {
        // Adjust 'world' to your actual map config filename (without .conf)
        'config_path' -> 'config/bluemap/maps/world.conf',
        'set_id' -> 'player-banners',
        'set_label' -> 'Player Banners',
        'icon_url' -> 'assets/banner.svg'
    }
);

// Event: Listen for player interacting with a block (Right-click)
__on_player_interacts_with_block(player, hand, block, face, hit_x, hit_y, hit_z) -> (
    // Check if the held item is a map
    held_item = query(player, 'held_item', hand);
    is_map = held_item:type == 'filled_map' || held_item:type == 'map';

    // Check if the block is a banner
    block_name = block:type;
    is_banner = endswith(block_name, '_banner');

    // If both conditions are met, process the banner
    if (is_map && is_banner,
        // Wait a tick to ensure the map NBT is updated by vanilla mechanics
        schedule(1, __process_banner_interaction(player, block, block_name));
    );
);

// Process the banner data and write to BlueMap config
__process_banner_interaction(player, block, block_name) -> (
    config = __banner_config();
    config_path = config:'config_path';
    set_id = config:'set_id';

    // Extract coordinates
    x = block:x;
    y = block:y;
    z = block:z;

    // Extract color from block name (e.g., 'red_banner' -> 'Red')
    color_raw = replace(block_name, 'minecraft:', '');
    color_raw = replace(color_raw, '_banner', '');
    color_raw = replace(color_raw, '_wall', '');
    color_name = capitalize(color_raw);

    // Generate unique marker ID
    marker_id = 'banner_' + to_string(x) + '_' + to_string(z) + '_' + to_string(tick_time());

    // Ensure folder exists
    file_create_dir('config/bluemap/maps');

    // Load existing BlueMap config or create base structure
    if (file_exists(config_path),
        data = decode_json(file_read(config_path));
    ,
        data = {};
    );

    // Ensure the Marker Set exists
    if (!has(data, 'marker-sets'),
        data:'marker-sets' = {};
    );

    if (!has(data:'marker-sets', set_id),
        data:'marker-sets':set_id = {
            'label' -> config:'set_label',
            'toggleable' -> true,
            'default-hidden' -> false,
            'sorting' -> 0,
            'markers' -> {}
        };
    );

    // Create the marker entry
    data:'marker-sets':set_id:'markers':marker_id = {
        'type' -> 'poi',
        'label' -> str('%s\'s %s Banner', player, color_name),
        'position' -> {'x' -> x, 'y' -> y, 'z' -> z},
        'detail' -> str('<b>Placed by:</b> %s<br/><b>Color:</b> %s<br/><b>Coords:</b> %d, %d, %d',
                       player, color_name, x, y, z),
        'icon' -> config:'icon_url',
        'anchor' -> {'x' -> 16, 'y' -> 32},
        'sorting' -> 0,
        'listed' -> true
    };

    // Write to BlueMap config file
    if (file_write(config_path, encode_json(data)),
        print(str('§a[BlueMap] Banner synced: %s\'s %s Banner at %d, %d, %d',
                 player, color_name, x, y, z));
    ,
        print('§c[BlueMap] Error: Could not write to map config file.');
    );
);

// Helper: Capitalize first letter
capitalize(str) -> (
    if (length(str) > 0,
        toupper(slice(str, 0, 1)) + slice(str, 1);
    ,
        str;
    )
);

// Admin command: Clear all banner markers
command('bluemap_clear_banners', 'ops', 'Removes all player banner markers from BlueMap', _(args) -> (
    config = __banner_config();
    config_path = config:'config_path';
    set_id = config:'set_id';

    if (file_exists(config_path),
        data = decode_json(file_read(config_path));
        if (has(data:'marker-sets', set_id),
            data:'marker-sets':set_id:'markers' = {};
            if (file_write(config_path, encode_json(data)),
                print('§a[BlueMap] All banner markers cleared.');
            ,
                print('§c[BlueMap] Error: Could not save changes.');
            );
        ,
            print('§e[BlueMap] No banner markers found.');
        );
    ,
        print('§e[BlueMap] Map config file not found.');
    );
));