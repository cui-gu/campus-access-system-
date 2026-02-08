create table official_companions
(
    id             int auto_increment
        primary key,
    appointment_id varchar(32)  not null,
    name           varchar(50)  not null,
    id_card        varchar(255) not null,
    phone          varchar(20)  not null,
    constraint official_companions_ibfk_1
        foreign key (appointment_id) references official_appointments (appointmentId)
);

create index appointment_id
    on official_companions (appointment_id);
