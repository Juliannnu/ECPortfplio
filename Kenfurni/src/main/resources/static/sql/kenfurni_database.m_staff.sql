insert into kenfurni_database.m_staff(staff_id,staff_name,staff_kana,staff_password,staff_authority_flag,staff_registday,staff_retirementday,valid_flag) values 
 (1,'井上浩二','イノウエコウジ','1234567890','0',DATE '2001-10-01',null,'0')
,(2,'中西花子','ナカニシハナコ','1234567890','1',DATE '2020-04-01',null,'0')
,(3,'上村健吾','ウエムラケンゴ','0987654321','2',DATE '2022-04-11',null,'0')
,(4,'田中次郎','タナカジロウ','1234567890','5',DATE '2022-04-01',null,'0')
,(5,'小林玲','コバヤシレイ','1234567890','9',DATE '2022-04-01',null,'0')
,(6,'スタッフ（無効）','スタッフ（ムコウ）','1234567890','9',DATE '2022-04-01',DATE '2022-10-31','9')
;
