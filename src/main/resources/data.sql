INSERT INTO shop_users (id, name) VALUES (1, '유진'), (2, '지민');
INSERT INTO product (name, price, stock) VALUES ('머그컵', 12000, 10), ('노트', 3500, 2);
INSERT INTO cart_item (user_id, product_id, quantity) VALUES (1, 1, 3);
INSERT INTO shop_orders (user_id, status) VALUES (2, 'PLACED');
INSERT INTO order_item (order_id, product_id, unit_price, quantity) VALUES (1, 2, 3000, 1);
