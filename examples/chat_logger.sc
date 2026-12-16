// Chat Logger - Saves server chat to log files with timestamps
__on_chat(player, message) -> (
    timestamp = strftime('%Y-%m-%d %H:%M:%S', time());
    log_entry = str('[%s] <%s> %s', timestamp, player, message);
    log_path = 'logs/chat/chat_' + strftime('%Y-%m-%d', time()) + '.log';

    file_create_dir('logs/chat');
    file_append(log_path, log_entry + '\n');
);