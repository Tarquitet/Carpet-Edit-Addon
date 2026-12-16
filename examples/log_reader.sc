// Log Reader - Reads the last N lines of the server log
command('log_tail <lines>', 'ops', 'Shows the last N lines of the server log', _(args) -> (
    lines = to_int(args:0);
    log_file = 'logs/latest.log';

    if (file_exists(log_file),
        content = file_read(log_file);
        all_lines = split(content, '\n');
        total = length(all_lines);
        start = max(0, total - lines);

        print(str('§a[LogReader] Last %d lines:', lines));
        for (range(start, total), i -> (
            print(str('§7%s', all_lines:i));
        ));
    ,
        print('§c[LogReader] Log file not found.');
    );
));