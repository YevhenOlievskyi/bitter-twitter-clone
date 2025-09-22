create table users(
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE ,
    password VARCHAR(255) NOT NULL,
    age INT NOT NULL ,
    country VARCHAR(255),
    createAt TIMESTAMP  DEFAULT CURRENT_TIMESTAMP,
    role varchar(100),
    user_status VARCHAR(100) NOT NULL
);

create table posts(
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(255) not null,
    text_post text,
    create_at TIMESTAMP  DEFAULT CURRENT_TIMESTAMP,
    user_id BIGINT NOT NULL,
    post_status VARCHAR(100) NOT NULL,
    constraint fk_posts_users foreign key (user_id) references users(id)
                  on delete cascade
);

create table comments(
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    post_id BIGINT NOT NULL,
    createAt TIMESTAMP NOT NULL  DEFAULT CURRENT_TIMESTAMP,
    comment VARCHAR(255) NOT NULL,
    comment_status varchar(100),
    constraint fk_comments_posts foreign key (post_id) references posts(id)
                     on delete cascade
);