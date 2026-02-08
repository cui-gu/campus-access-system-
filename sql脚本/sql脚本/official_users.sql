create table official_users
(
    id              int auto_increment
        primary key,
    name            varchar(50)                                                 not null,
    idCard          varchar(255)                                                not null comment '身份证号',
    phone           varchar(20)                                                 not null,
    visitorCount    int                                      default 1          not null comment '访客数量',
    auditStatus     enum ('pending', 'approved', 'rejected') default 'approved' null comment '预约类型',
    appointmentDate datetime                                                    null comment '预约日期',
    officialHost    varchar(50)                                                 null comment '接待人姓名',
    hostPhone       varchar(20)                                                 null comment '接待人联系方式',
    constraint idCard
        unique (idCard)
);
