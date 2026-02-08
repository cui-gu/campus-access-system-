create table social_users
(
    id              int auto_increment
        primary key,
    name            varchar(50)                                                 not null comment '预约姓名',
    idCard          varchar(255)                                                not null comment '身份证号',
    phone           varchar(20)                                                 not null comment '电话号码',
    visitorCount    int                                      default 1          not null comment '访客数量',
    auditStatus     enum ('pending', 'approved', 'rejected') default 'approved' null comment '预约类型',
    appointmentDate datetime                                                    null comment '预约日期',
    constraint idCard
        unique (idCard)
);
