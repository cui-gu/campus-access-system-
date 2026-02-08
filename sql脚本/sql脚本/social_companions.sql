create table social_companions
(
    id             int auto_increment
        primary key,
    appointment_id varchar(50)  not null,
    name           varchar(50)  not null,
    id_card        varchar(255) not null,
    phone          varchar(20)  not null
);

create index appointment_id
    on social_companions (appointment_id);

