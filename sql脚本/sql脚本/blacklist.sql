create table blacklist
(
    id          int auto_increment
        primary key,
    user_id     varchar(255)                        not null,
    user_name   varchar(255)                        not null,
    reason      text                                null,
    create_time timestamp default CURRENT_TIMESTAMP null
);
