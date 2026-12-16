// BlueMap Markers - Adds POI markers to BlueMap without extra mods
// Uses Carpet Edit Addon to manipulate the markers.json file directly.
// THIS IS JUST AN EXAMPLE

// Main function that adds the marker
__add_bluemap_marker(args) -> (
    label = args:0;
    x = to_int(args:1);
    y = to_int(args:2);
    z = to_int(args:3);
    detail = args:4;

    // PATH: Adjust 'world' to your map ID in BlueMap (e.g. 'world', 'nether', 'the_end')
    markers_path = 'bluemap/web/world/markers.json';
    set_id = 'carpet-edit-markers';
    marker_id = 'marker_' + to_string(x) + '_' + to_string(z);

    // Ensure the folder exists
    file_create_dir('bluemap/web/world');

    // 1. Load existing data or create base structure
    if (file_exists(markers_path),
        data = decode_json(file_read(markers_path));
    ,
        data = {
            'marker-sets' -> {
                set_id -> {
                    'label' -> 'Carpet Edit Markers',
                    'toggleable' -> true,
                    'default-hidden' -> false,
                    'sorting' -> 0,
                    'markers' -> {}
                }
            }
        };
    );

    // 2. Ensure the Marker Set exists
    if (!has(data:'marker-sets', set_id),
        data:'marker-sets':set_id = {
            'label' -> 'Carpet Edit Markers',
            'toggleable' -> true,
            'default-hidden' -> false,
            'sorting' -> 0,
            'markers' -> {}
        };
    );

    // 3. Inject the new marker
    data:'marker-sets':set_id:'markers':marker_id = {
        'type' -> 'poi',
        'label' -> label,
        'position' -> {'x' -> x, 'y' -> y, 'z' -> z},
        'detail' -> detail,
        'sorting' -> 0
    };

    // 4. Save changes to file
    if (file_write(markers_path, encode_json(data)),
        print(str('§a[BlueMap] Marker added: %s at %d, %d, %d', label, x, y, z));
    ,
        print('§c[BlueMap] Error: Could not write to markers file.');
    );
);

// Register command: /bluemap_add <label> <x> <y> <z> <detail>
command('bluemap_add <label> <x> <y> <z> <detail>', 'ops', 'Adds a POI marker to BlueMap', __add_bluemap_marker);