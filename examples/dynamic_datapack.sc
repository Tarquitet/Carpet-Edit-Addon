// Dynamic Datapack - Generates datapack functions based on game events
__on_player_changes_dimension(player, from_dim, to_dim) -> (
    if (to_dim == 'minecraft:the_nether',
        function_path = 'datapacks/custom/data/custom/functions/nether_entry.mcfunction';
        file_create_dir('datapacks/custom/data/custom/functions');

        command = str('execute as %s run say Welcome to the Nether!', player);
        file_append(function_path, command + '\n');

        print(str('§a[DynamicDatapack] Added nether entry command for %s', player));
    );
);