INSERT INTO categories (id, name, description, sort_order, is_visible_on_home) VALUES
(1, 'Монобукеты', 'Букеты из одного вида цветка', 1, TRUE),
(2, 'Авторские букеты', 'Уникальные композиции флориста', 2, TRUE),
(3, 'Букеты в коробке', 'Композиции в коробках разных размеров', 3, TRUE),
(4, 'VIP-букеты', 'Премиальные и редкие композиции', 4, FALSE);

INSERT INTO bouquets (id, name, short_description, description, price, old_price, category_id, size, is_popular, image, hidden) VALUES
(101, 'Летний микс', 'Нежность и свежесть в пастельных оттенках', 'Авторский букет из сезонных цветов...', 8000.00, NULL, 2, 'MEDIUM', TRUE, '/images/bouquets/101.jpg', false),
(102, 'Белая нежность', 'Монобукет из белых роз', 'Идеален для особых случаев...', 5000.00, NULL, 1, 'MEDIUM', TRUE, '/images/bouquets/102.png', false),
(103, 'Кремовая гармония', 'Нежные кремовые розы', 'Идеально подчеркивают утончённость...', 6000.00, 7500.00, 1, 'SMALL', FALSE, '/images/bouquets/103.jpg', false),
(104, 'Пастельный шик', 'Композиция в коробке', 'Легкая, воздушная и стильная композиция...', 5500.00, NULL, 3, 'MEDIUM', FALSE, '/images/bouquets/104.jpg', false),
(105, 'Королевский букет', 'Премиальные цветы', 'Авторская композиция из редких цветов...', 10000.00, NULL, 4, 'LARGE', TRUE, '/images/bouquets/105.jpg', false),
(106, 'Розовый поцелуй', 'Сладкая нежность из роз', 'Идеален для романтических моментов...', 4500.00, NULL, 1, 'MEDIUM', FALSE, '/images/bouquets/106.jpg', false);

INSERT INTO bouquet_tags (bouquet_id, sort_order, tag_value) VALUES
(101, 0, 'popular'),
(101, 1, 'pink'),
(101, 2, 'for-her'),
(102, 0, 'white'),
(102, 1, 'classic'),
(103, 0, 'sale'),
(103, 1, 'cream'),
(104, 0, 'box'),
(104, 1, 'pastel'),
(105, 0, 'vip'),
(105, 1, 'luxury'),
(106, 0, 'pink'),
(106, 1, 'romantic');

INSERT INTO bouquet_color_palette (bouquet_id, sort_order, color_value) VALUES
(101, 0, 'pink'),
(101, 1, 'white'),
(102, 0, 'white'),
(103, 0, 'cream'),
(104, 0, 'pink'),
(104, 1, 'cream'),
(105, 0, 'red'),
(105, 1, 'white'),
(106, 0, 'pink');

INSERT INTO bouquet_gallery (bouquet_id, sort_order, image_url) VALUES
(101, 0, '/images/bouquets/101-1.jpg');

INSERT INTO reviews (id, author_name, text, avatar, source, source_link) VALUES
(1, 'Вафо', 'Заказываю не первый раз - всё как всегда идеально!', '/images/reviews/rev1.jpg', '2gis', 'https://2gis.kg/'),
(2, 'Жибек', 'Великолепные букеты и очень быстрая доставка', '/images/reviews/rev2.jpg', '2gis', 'https://2gis.kg/');

INSERT INTO stores (id, city, address, work_time, map_link, phone, whatsapp, instagram) VALUES
(1, 'Бишкек', 'ул. 7 апреля, 3/1', '9:00-00:00', 'https://2gis.kg/bishkek/geo/70000001082843898', '+996 703-39-78-15', '996703397815', '@flowery.kg');

INSERT INTO hero_sections (id, title, subtitle, button_text, route_to) VALUES
(1, 'Цветы, которые говорят за вас', 'Доставка день в день. Свежие букеты с любовью.', 'Перейти в каталог', '/catalog');

INSERT INTO hero_images (hero_section_id, sort_order, image_url) VALUES
(1, 0, '/hero/hero0.jpg'),
(1, 1, '/hero/hero1.jpg');

INSERT INTO home_pages (id, hero_section_id) VALUES
(1, 1);

INSERT INTO why_us_items (id, home_page_id, title, text, sort_order) VALUES
(1, 1, 'Свежие цветы', 'Работаем только с проверенными поставщиками', 1),
(2, 1, 'Быстрая доставка', 'Собираем и доставляем в течение часа', 2),
(3, 1, 'Индивидуальный подход', 'Флорист подбирает букет под настроение', 3);

INSERT INTO static_pages (id, type) VALUES
(1, 'ABOUT'),
(2, 'DELIVERY'),
(3, 'CONTACTS');

INSERT INTO static_page_sections (id, page_id, title, text, image, sort_order) VALUES
(1, 1, 'О нас', 'Мы создаём букеты, которые говорят вместо слов. Для нас это не просто композиции - это история, настроение и маленький праздник, который можно подарить кому угодно: близким, друзьям или себе.', 'https://letoflowers.ru/upload/resize_cache/iblock/fcd/998_998_1a8f766215d9cf9db5b3c5d9efaf2a0c4/iuw11ieftckoi46eppny0xeui30tv7nc.jpeg', 1),
(3, 1, 'О нас', 'Мы тщательно подбираем каждую деталь - от оттенков до аромата - чтобы каждый букет выглядел гармонично, свежо и запоминался надолго. Наша мастерская работает с любовью к делу и уважением к каждому клиенту.', 'https://kartin.papik.pro/uploads/posts/2023-06/thumbs/1687149709_kartin-papik-pro-p-kartinki-s-devushkami-s-tsvetami-v-rukakh-12.jpg', 3),
(5, 1, 'О нас', 'Мы верим, что цветы могут нести эмоции, менять настроение и оставлять тёплые воспоминания, и именно это стараемся передать в каждом заказе.', 'https://mgorosk.sedobnye-bukety.ru/wp-content/uploads/2020/12/Sedobnyj-buket-6.-Buket-iz-fruktov.-Inzhir-hrizantema-golubika-ezhevika.jpg', 5),
(7, 2, 'Доставка', 'Мы доставляем букеты по всему городу быстро и аккуратно. Курьер бережно привозит композицию в течение 60 минут после оформления заказа, чтобы цветы оставались свежими и радовали получателя с первого взгляда.', null, 1),
(8, 2, 'Оплата', 'Вы можете оплатить заказ любым удобным способом: наличными, банковской картой или онлайн-платежами. Всё просто, быстро и безопасно - выбирайте то, что подходит именно вам.', null, 2),
(9, 3, 'Контакты', 'Свяжитесь с любым нашим магазином всевозможным удобным вам способом.', 'https://www.ogorod.ru/images/cache/460x306/crop/images%7Ccms-image-000100692.JPG', 1);
