create table social_appointments
(
    appointmentId   varchar(36)       not null
        primary key,
    applicantName   varchar(100)      not null comment '申请人姓名',
    idCard          varchar(255)      not null comment '申请人身份证号',
    unit            varchar(200)      null comment '所在单位',
    phone           varchar(20)       null comment '联系电话',
    campus          varchar(50)       null comment '预约校区',
    appointmentDate datetime          null comment '预约日期',
    entryTime       varchar(20)       null comment '进校时间',
    exitTime        varchar(20)       null comment '离校时间',
    applyDate       datetime          null comment '申请日期',
    auditStatus     tinyint default 0 null comment '审核状态（0:待审核，1:已通过，2:已拒绝）',
    visitorCount    int     default 1 null comment '访客人数',
    vehicleInfo     varchar(100)      null comment '车辆信息（可选）',
    transport       varchar(20)       null comment '交通方式'
);

