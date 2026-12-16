// Config Editor - Edits other mods' configs from in-game
command('carpet_set <rule> <value>', 'ops', 'Sets a Carpet rule value', _(args) -> (
    rule = args:0;
    value = args:1;
    config_path = 'config/carpet.conf';

    if (file_exists(config_path),
        content = file_read(config_path);
        lines = split(content, '\n');
        new_lines = l();
        found = false;

        for (lines, line -> (
            if (startswith(line, rule + '='),
                new_lines = push(new_lines, rule + '=' + value);
                found = true;
            ,
                new_lines = push(new_lines, line);
            );
        ));

        if (!found,
            new_lines = push(new_lines, rule + '=' + value);
        );

        file_write(config_path, join(new_lines, '\n'));
        print(str('§a[ConfigEditor] Set %s = %s', rule, value));
    ,
        print('§c[ConfigEditor] Carpet config not found.');
    );
));