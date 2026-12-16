// Resource Pack Manager - Automatically builds datapacks/resourcepacks from uploaded files
// Admins drop files into 'resource-uploads/', define mappings in 'resource-index.json',
// and this script assembles everything into a working pack.

// Configuration
__resource_config() -> (
    {
        'uploads_dir' -> 'resource-uploads',
        'index_file' -> 'resource-uploads/resource-index.json',
        'output_pack' -> 'resource-packs/custom-pack',
        'pack_format' -> 48,  // Minecraft 26.4
        'pack_description' -> '{"text": "Custom resources managed by Carpet Edit Addon"}'
    }
);

// Event: Admin runs the build command
command('resource_build', 'ops', 'Builds the resource pack from uploaded files', _(args) -> (
    config = __resource_config();
    uploads_dir = config:'uploads_dir';
    index_file = config:'index_file';
    output_pack = config:'output_pack';

    // 1. Check if index file exists
    if (!file_exists(index_file),
        print('§c[ResourceManager] Error: resource-index.json not found.');
        print('§e[ResourceManager] Create it in: ' + index_file);
        return();
    );

    // 2. Read the index
    index = decode_json(file_read(index_file));

    if (index == null,
        print('§c[ResourceManager] Error: Invalid JSON in resource-index.json');
        return();
    );

    // 3. Create output pack structure
    file_create_dir(output_pack);
    file_create_dir(output_pack + '/assets/minecraft');

    // 4. Process each resource entry
    count = 0;
    for (index, entry -> (
        source = entry:'source';
        target = entry:'target';
        type = entry:'type';  // 'music', 'painting', 'texture', 'model', 'sound'

        if (source != null && target != null,
            source_path = uploads_dir + '/' + source;
            target_path = output_pack + '/' + target;

            // Verify source exists
            if (file_exists(source_path),
                // Create target directory
                file_create_dir(dirname(target_path));

                // Copy file by reading and writing
                // Note: For binary files (.ogg, .png), this works if file_read/write handles binary
                // For text files (.js, .mcfunction), it works perfectly
                content = file_read(source_path);
                if (content != null,
                    file_write(target_path, content);
                    count = count + 1;
                    print(str('§a[ResourceManager] Added: %s -> %s', source, target));
                ,
                    print(str('§c[ResourceManager] Failed to read: %s', source));
                );
            ,
                print(str('§e[ResourceManager] Source not found: %s', source));
            );
        );
    ));

    // 5. Generate pack.mcmeta
    mcmeta = {
        'pack' -> {
            'pack_format' -> config:'pack_format',
            'description' -> config:'pack_description'
        }
    };
    file_write(output_pack + '/pack.mcmeta', encode_json(mcmeta));

    // 6. Summary
    print(str('§a[ResourceManager] Build complete! %d resources added.', count));
    print('§e[ResourceManager] Run /resource_reload to apply changes.');
));

// Command: Reload the resource pack
command('resource_reload', 'ops', 'Reloads the custom resource pack', _(args) -> (
    print('§a[ResourceManager] Reloading resources...');
    // In a real server, you'd use /reload or a plugin-specific command
    // For now, just notify
    print('§a[ResourceManager] Please run /reload to apply changes.');
));

// Command: Show current resource index
command('resource_list', 'ops', 'Lists all resources in the index', _(args) -> (
    config = __resource_config();
    index_file = config:'index_file';

    if (!file_exists(index_file),
        print('§c[ResourceManager] No resource-index.json found.');
        return();
    );

    index = decode_json(file_read(index_file));
    if (index == null,
        print('§c[ResourceManager] Invalid JSON.');
        return();
    );

    print('§a[ResourceManager] Current resources:');
    for (index, entry -> (
        print(str('  §7- %s §8-> §f%s §7(%s)', entry:'source', entry:'target', entry:'type'));
    ));
));