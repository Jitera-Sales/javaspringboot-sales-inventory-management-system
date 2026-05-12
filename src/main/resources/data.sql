-- Seed data for development (H2)

INSERT INTO inventory_category (category_id, category_name) VALUES
  ('CAT-001', '電子機器'),
  ('CAT-002', '食品'),
  ('CAT-003', '衣料品'),
  ('CAT-004', '家具'),
  ('CAT-005', '日用品');

INSERT INTO product (product_code, product_name, category, weight, price) VALUES
  ('P-001', 'サンプル商品A', '電子機器', '1.5 kg', 12500.00),
  ('P-002', 'サンプル商品B', '食品',   '0.5 kg',   850.00),
  ('P-003', 'サンプル商品C', '衣料品', '0.8 kg',  3200.00),
  ('P-004', 'サンプル商品D', '電子機器', '2.0 kg', 45000.00),
  ('P-005', 'サンプル商品E', '日用品', '0.3 kg',   680.00);

INSERT INTO customer (customer_no, billing_name, billing_address, billing_landmark, billing_city, billing_state, billing_zipcode,
                      shipping_name, shipping_address, shipping_landmark, shipping_city, shipping_state, shipping_zipcode,
                      phone, email, mobile_no, fax_no, notes) VALUES
  ('SD-001', '株式会社サンプル', '千代田区丸の内1-1-1', '', '千代田区', '東京都', '100-0005',
   '株式会社サンプル 物流部', '江東区東雲1-2-3', '', '江東区', '東京都', '135-0062',
   '03-1234-5678', 'info@sample.co.jp', '090-1234-5678', '03-1234-5679', ''),
  ('SD-002', 'テスト商事株式会社', '北区梅田1-2-3', '', '大阪市北区', '大阪府', '530-0001',
   'テスト商事株式会社', '北区梅田1-2-3', '', '大阪市北区', '大阪府', '530-0001',
   '06-9876-5432', 'contact@test-trading.jp', '', '', '大口顧客');

INSERT INTO stock (stock_id, product_code, product_name, category, weight, cartons, packets, total_packets, stock_date) VALUES
  ('ST-001', 'P-001', 'サンプル商品A', '電子機器', '1.5 kg', 10, 20, 200, '2026-05-10'),
  ('ST-002', 'P-002', 'サンプル商品B', '食品',     '0.5 kg',  5, 15,  75, '2026-05-09'),
  ('ST-003', 'P-003', 'サンプル商品C', '衣料品',   '0.8 kg',  8, 12,  96, '2026-05-08'),
  ('ST-004', 'P-004', 'サンプル商品D', '電子機器', '2.0 kg',  3, 10,  30, '2026-05-07');
