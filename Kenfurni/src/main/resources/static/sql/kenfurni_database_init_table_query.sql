-- 大分類テーブル
drop table if exists `m_category`;
CREATE TABLE `m_category` (
  `category_id` int(2) unsigned zerofill NOT NULL AUTO_INCREMENT COMMENT '大分類ID:AUTO_INCREMENT ZEROFILL指定',
  `category_name` varchar(255) NOT NULL COMMENT 'カテゴリー名',
  `valid_flag` char(1) NOT NULL COMMENT '有効/無効フラグ:0:有効　9:無効(削除扱い)',
  PRIMARY KEY (`category_id`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='大分類テーブル';



-- 商品テーブル
drop table if exists `m_product`;
CREATE TABLE `m_product` (
  `product_id` char(11) NOT NULL COMMENT '商品ID:9999-999999',
  `product_name` varchar(255) NOT NULL COMMENT '商品名',
  `category_id` int(2) unsigned zerofill NOT NULL COMMENT '大分類ID:ZEROFILL指定',
  `subcategory_id` int(2) unsigned zerofill NOT NULL COMMENT '中分類ID:ZEROFILL指定',
  `product_price` int NOT NULL COMMENT '価格',
  `product_discount_price` int DEFAULT NULL COMMENT '割引価格',
  `product_image` varchar(255) DEFAULT NULL COMMENT '画像ファイル名',
  `product_size` varchar(255) DEFAULT NULL COMMENT 'サイズ',
  `product_color` varchar(255) DEFAULT NULL COMMENT '色',
  `product_material` varchar(255) DEFAULT NULL COMMENT '素材',
  `product_weight` varchar(255) DEFAULT NULL COMMENT '重量',
  `product_packingsize` varchar(255) DEFAULT NULL COMMENT '梱包サイズ',
  `product_manufacture` varchar(255) DEFAULT NULL COMMENT '製造国',
  `product_sale_startday` date NOT NULL COMMENT '販売開始年月日',
  `product_sale_stopday` date DEFAULT NULL COMMENT '販売停止年月日',
  `comment` text COMMENT 'コメント',
  `valid_flag` char(1) NOT NULL COMMENT '有効/無効フラグ:0:有効　9:無効(削除扱い)',
  PRIMARY KEY (`product_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='商品テーブル';



-- 商品在庫テーブル
drop table if exists `m_product_stock`;
CREATE TABLE `m_product_stock` (
  `product_id` char(11) NOT NULL DEFAULT '' COMMENT '商品ID:9999-999999',
  `product_stock` int NOT NULL COMMENT '在庫数',
  PRIMARY KEY (`product_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='商品在庫テーブル';



-- スタッフテーブル
drop table if exists `m_staff`;
CREATE TABLE `m_staff` (
  `staff_id` int(4) unsigned zerofill NOT NULL AUTO_INCREMENT COMMENT 'スタッフID:AUTO_INCREMENT ZEROFILL指定',
  `staff_name` varchar(255) NOT NULL COMMENT 'スタッフ氏名',
  `staff_kana` varchar(255) NOT NULL COMMENT 'スタッフ氏名(カナ)',
  `staff_password` varchar(255) NOT NULL COMMENT 'パスワード:10文字以上',
  `staff_authority_flag` char(1) NOT NULL COMMENT '権限フラグ:0:社員 1:契約社員 2:委託業者 5:アルバイト 9:その他',
  `staff_registday` date NOT NULL COMMENT '登録年月日',
  `staff_retirementday` date DEFAULT NULL COMMENT '無効年月日',
  `valid_flag` char(1) NOT NULL COMMENT '有効/無効フラグ:0:有効　9:無効(削除扱い)',
  PRIMARY KEY (`staff_id`)
) ENGINE=InnoDB AUTO_INCREMENT=8 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='スタッフテーブル';



-- 中分類テーブル
drop table if exists `m_subcategory`;
CREATE TABLE `m_subcategory` (
  `category_id` int(2) unsigned zerofill NOT NULL COMMENT '大分類ID:ZEROFILL指定',
  `subcategory_id` int(2) unsigned zerofill NOT NULL COMMENT '中分類ID:ZEROFILL指定',
  `subcategory_name` varchar(255) NOT NULL COMMENT 'カテゴリー名',
  `valid_flag` char(1) NOT NULL COMMENT '有効/無効フラグ:0:有効　9:無効(削除扱い)',
  PRIMARY KEY (`category_id`,`subcategory_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='中分類テーブル';



-- 売上テーブル
drop table if exists `t_earnings` cascade;
CREATE TABLE `t_earnings` (
  `year` int NOT NULL COMMENT '西暦年',
  `category_id` int(2) unsigned zerofill NOT NULL COMMENT '大分類:ZEROFILL指定',
  `subcategory_id` int(2) unsigned zerofill NOT NULL COMMENT '中分離:ZEROFILL指定',
  `product_id` char(11) NOT NULL COMMENT '商品コード',
  `sales_count_01` int DEFAULT NULL COMMENT '売上個数(1月)',
  `sales_amount_01` int DEFAULT NULL COMMENT '売上金額(1月)',
  `sales_count_02` int DEFAULT NULL COMMENT '売上個数(2月)',
  `sales_amount_02` int DEFAULT NULL COMMENT '売上金額(2月)',
  `sales_count_03` int DEFAULT NULL COMMENT '売上個数(3月)',
  `sales_amount_03` int DEFAULT NULL COMMENT '売上金額(3月)',
  `sales_count_04` int DEFAULT NULL COMMENT '売上個数(4月)',
  `sales_amount_04` int DEFAULT NULL COMMENT '売上金額(4月)',
  `sales_count_05` int DEFAULT NULL COMMENT '売上個数(5月)',
  `sales_amount_05` int DEFAULT NULL COMMENT '売上金額(5月)',
  `sales_count_06` int DEFAULT NULL COMMENT '売上個数(6月)',
  `sales_amount_06` int DEFAULT NULL COMMENT '売上金額(6月)',
  `sales_count_07` int DEFAULT NULL COMMENT '売上個数(7月)',
  `sales_amount_07` int DEFAULT NULL COMMENT '売上金額(7月)',
  `sales_count_08` int DEFAULT NULL COMMENT '売上個数(8月)',
  `sales_amount_08` int DEFAULT NULL COMMENT '売上金額(8月)',
  `sales_count_09` int DEFAULT NULL COMMENT '売上個数(9月)',
  `sales_amount_09` int DEFAULT NULL COMMENT '売上金額(9月)',
  `sales_count_10` int DEFAULT NULL COMMENT '売上個数(10月)',
  `sales_amount_10` int DEFAULT NULL COMMENT '売上金額(10月)',
  `sales_count_11` int DEFAULT NULL COMMENT '売上個数(11月)',
  `sales_amount_11` int DEFAULT NULL COMMENT '売上金額(11月)',
  `sales_count_12` int DEFAULT NULL COMMENT '売上個数(12月)',
  `sales_amount_12` int DEFAULT NULL COMMENT '売上金額(12月)',
  PRIMARY KEY (`year`,`product_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='売上テーブル';



-- 会員テーブル
drop table if exists `t_member`;
CREATE TABLE `t_member` (
  `member_id` int(6) unsigned zerofill NOT NULL AUTO_INCREMENT COMMENT '会員ID:AUTO_INCREMENT ZEROFILL指定',
  `member_mail` varchar(255) NOT NULL COMMENT 'メールアドレス',
  `member_name` varchar(255) NOT NULL COMMENT '名前',
  `member_kana` varchar(255) NOT NULL COMMENT '名前(カナ)',
  `member_post` char(7) NOT NULL COMMENT '郵便番号:ハイフンなし',
  `member_address` varchar(255) NOT NULL COMMENT '住所',
  `member_phone` varchar(11) NOT NULL COMMENT '電話番号:ハイフンなし',
  `member_birthday` date NOT NULL COMMENT '生年月日',
  `member_payment` char(1) NOT NULL COMMENT '支払方法:1:クレジットカード 9:現金',
  `credit_type` char(1) DEFAULT NULL COMMENT 'クレジットカード種類:1:VISA 2:UC 3:Master 4:JCB 5:AMERICAN EXPRESS 9:その他',
  `credit_number` varchar(15) DEFAULT NULL COMMENT 'クレジットカード番号',
  `credit_name` varchar(255) DEFAULT NULL COMMENT 'クレジットカードサイン名',
  `credit_security_number` varchar(5) DEFAULT NULL COMMENT 'セキュリティー番号',
  `member_password` varchar(255) NOT NULL COMMENT 'パスワード:10文字以上',
  `member_point` int DEFAULT NULL COMMENT 'ポイント',
  `signup_day` date NOT NULL COMMENT '入会年月日',
  `withdrawal_day` date DEFAULT NULL COMMENT '退会年月日',
  `comment` text COMMENT 'コメント',
  `valid_flag` char(1) NOT NULL COMMENT '有効/無効フラグ:0:有効　9:無効(退会)',
  PRIMARY KEY (`member_id`)
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='会員テーブル';



-- 会員購入履歴テーブル
drop table if exists `t_member_history` cascade;
CREATE TABLE `t_member_history` (
  `purchase_id` int(6) unsigned zerofill NOT NULL AUTO_INCREMENT COMMENT '購入ID:AUTO_INCREMENT ZEROFILL指定',
  `member_id` int(6) unsigned zerofill NOT NULL COMMENT '会員ID:ZEROFILL指定',
  `used_point` int NOT NULL COMMENT '使用ポイント',
  `total_amount` int NOT NULL COMMENT '合計金額',
  `used_point_total_amount` int NOT NULL COMMENT 'ポイント使用後合計金額',
  `cancel_flag` char(1) NOT NULL COMMENT '購入/キャンセルフラグ:0:購入　9:キャンセル',
  `purchase_day` date NOT NULL COMMENT '購入年月日',
  `sent_day` date DEFAULT NULL COMMENT '発送済年月日',
  `cancel_day` date DEFAULT NULL COMMENT 'キャンセル年月日',
  `valid_flag` char(1) NOT NULL COMMENT '有効/無効フラグ:0:有効　9:無効(削除扱い)',
  PRIMARY KEY (`purchase_id`)
) ENGINE=InnoDB AUTO_INCREMENT=29 DEFAULT CHARSET=utf8 COMMENT='会員購入履歴テーブル';



-- 会員購入履歴商品明細テーブル
drop table if exists `t_member_history_product_list` cascade;
CREATE TABLE `t_member_history_product_list` (
  `purchase_id` int(6) unsigned zerofill NOT NULL COMMENT '購入ID:ZEROFILL指定',
  `purchase_id_number` int(2) unsigned zerofill NOT NULL COMMENT '明細番号:ZEROFILL指定',
  `product_id` char(11) NOT NULL COMMENT '商品ID',
  `product_purchase_price` int NOT NULL COMMENT '購入価格',
  `purchase_quantity` int NOT NULL COMMENT '購入数量',
  PRIMARY KEY (`purchase_id`,`purchase_id_number`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='会員購入履歴商品明細テーブル';



-- 発送テーブル
drop table if exists `t_product_send`;
CREATE TABLE `t_product_send` (
  `purchase_id` int(6) unsigned zerofill NOT NULL AUTO_INCREMENT COMMENT '購入ID:ZEROFILL指定',
  `purchase_id_number` int(2) unsigned zerofill NOT NULL COMMENT '明細番号:ZEROFILL指定',
  `member_id` int(6) unsigned zerofill NOT NULL COMMENT '会員ID',
  `purchase_day` date NOT NULL COMMENT '購入年月日',
  `product_id` char(11) NOT NULL COMMENT '商品ID:9999-999999',
  `purchase_product_quantity` int NOT NULL COMMENT '購入数量',
  `member_payment` char(1) NOT NULL COMMENT '支払方法:1:クレジットカード 9:現金',
  `designation` char(1) NOT NULL COMMENT '発送指定:0:通常発送　9:期日指定',
  `send_schedule_day` date NOT NULL COMMENT '発送嵐阡N月日',
  `sent_day` date DEFAULT NULL COMMENT '発送済年月日',
  PRIMARY KEY (`purchase_id`,`purchase_id_number`)
) ENGINE=InnoDB AUTO_INCREMENT=29 DEFAULT CHARSET=utf8 COMMENT='発送テーブル';



-- 検索キーワードテーブル
drop table if exists `t_search_keyword`;
CREATE TABLE `t_search_keyword` (
  `member_id` int(6) unsigned zerofill DEFAULT NULL COMMENT '会員ID:ZEROFILL指定',
  `search_day` datetime NOT NULL COMMENT '検索年月日',
  `keyword` varchar(255) NOT NULL COMMENT 'フリーキーワード'
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='検索キーワードテーブル';



ALTER TABLE `m_category` auto_increment = 1;
ALTER TABLE `m_staff` auto_increment = 1;
ALTER TABLE `t_member` auto_increment = 1;
ALTER TABLE `t_member_history` auto_increment = 1;
ALTER TABLE `t_product_send` auto_increment = 1;



