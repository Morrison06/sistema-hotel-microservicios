CREATE DATABASE IF NOT EXISTS db_hotel CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
CREATE DATABASE IF NOT EXISTS db_habitacion CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
CREATE DATABASE IF NOT EXISTS db_categoria CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

GRANT ALL PRIVILEGES ON db_hotel.* TO 'hotel_user'@'%';
GRANT ALL PRIVILEGES ON db_habitacion.* TO 'hotel_user'@'%';
GRANT ALL PRIVILEGES ON db_categoria.* TO 'hotel_user'@'%';
FLUSH PRIVILEGES;
