create table operation_log
(
    id                bigint auto_increment
        primary key,
    user_id           varchar(50)  not null comment '操作用户ID',
    username          varchar(50)  not null comment '操作用户名',
    operation_type    varchar(50)  not null comment '操作类型(如LOGIN,VIEW_APPOINTMENT)',
    operation_content text         null comment '操作内容详情',
    ip_address        varchar(50)  null comment '操作IP地址',
    user_agent        varchar(255) null comment '用户代理信息',
    operation_time    datetime     not null comment '操作时间',
    execution_time    bigint       null comment '操作执行时间(毫秒)',
    result            varchar(20)  not null comment '操作结果(SUCCESS,FAIL)',
    error_message     text         null comment '错误信息(如果有)'
);

