create table if not exists Taco_Order (
    id identity,
    delivery_name varchar(50) not null,
    delivery_street varchar(50) not null,
    delivery_city varchar(50) not null,
    delivery_state varchar(2) not null,
    delivery_zip varchar(10) not null,
    cc_number varchar(16) not null,
    cc_expiration varchar(5) not null,
    cc_cvv varchar(3) not null,
    placed_at timestamp not null,
    primary key (id)
);

create table if not exists Ingredient (
    id varchar(4) not null,
    name varchar(25) not null,
    type varchar(10) not null,
    primary key (id)
);

create table if not exists Taco (
    id identity,
    name varchar(50) not null,
    taco_order_id bigint not null,
    taco_index_in_order bigint not null, -- Order contains list of ordered tacos, and it is an id of current taco in this list
    created_at timestamp not null,
    primary key (id)
);

create table if not exists Ingredient_Ref (
    id identity,
    ingredient varchar(4) not null,
    taco_id bigint not null,
    primary key (id)
);

alter table Taco
add foreign key (taco_order_id) references Taco_Order(id);

alter table Ingredient_Ref
add foreign key (ingredient) references Ingredient(id);

alter table Ingredient_Ref
add foreign key (taco_id) references Taco(id);