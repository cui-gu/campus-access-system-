create table admins
(
    name         varchar(45)          null,
    nickname     varchar(45)          not null
        primary key,
    password     varchar(255)         null,
    deptName     varchar(45)          null,
    telephone    varchar(45)          null,
    socialRight  tinyint(1) default 0 null,
    officalRight tinyint(1) default 0 null,
    role         varchar(45)          null
);
