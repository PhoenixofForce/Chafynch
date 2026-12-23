CREATE TABLE tea_image (
    tea_id    BIGINT NOT NULL references tea(id) ON DELETE CASCADE,
    image_id    UUID NOT NULL references image(id) ON DELETE CASCADE,
    position    INT NOT NULL,
    PRIMARY KEY (tea_id, image_id)
);
