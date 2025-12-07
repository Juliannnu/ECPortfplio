package jp.co.kenfurni.staff.domain.repository;

import java.sql.Date;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import jp.co.kenfurni.staff.domain.entity.PurchaseItem;
import jp.co.kenfurni.staff.domain.entity.SendListEntity;

@Repository
public class StaffSendListRepository {

	private final JdbcTemplate jdbcTemplate;

	public StaffSendListRepository(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	public List<SendListEntity> findSendList(String status, String date) {
		StringBuilder sql = new StringBuilder("""
				    SELECT
				    m.member_post AS 郵便番号,
				    m.member_address AS 住所,
				    m.member_phone AS 電話番号,
				    m.member_name AS 氏名,
				    h.purchase_id AS 購入ID,
				    h.purchase_day AS 購入日,
				    m.member_payment AS 支払方法,
				    h.used_point_total_amount AS 請求金額,
				    s.send_schedule_day AS 発送予定年月日,
				    p.product_name AS 商品名,
				    d.purchase_quantity AS 数量,
				    d.product_purchase_price AS 購入価格,
				    (d.purchase_quantity * d.product_purchase_price) AS 金額
				FROM
				    t_member_history h
				JOIN t_member m
				    ON h.member_id = m.member_id
				JOIN t_member_history_product_list d
				    ON h.purchase_id = d.purchase_id
				JOIN m_product p
				    ON d.product_id = p.product_id
				JOIN t_product_send s
				    ON h.purchase_id = s.purchase_id
				WHERE 1=1
						""");

		List<Object> params = new ArrayList<>();

		// 発送状態の条件
		if (status == null || "未発送".equals(status)) {
			/*sql.append(" AND h.sent_day IS NULL ");*/
			sql.append(" AND s.sent_day IS NULL ");
		} else if ("発送済".equals(status)) {
			/*sql.append(" AND h.sent_day IS NOT NULL ");*/
			sql.append(" AND s.sent_day IS NOT NULL ");
		}

		if (date != null && !date.isEmpty()) {
			if ("未発送".equals(status)) {
				/*sql.append(" AND h.purchase_day = ? ");*/
				sql.append(" AND s.send_schedule_day = ? ");
				params.add(Date.valueOf(LocalDate.parse(date, DateTimeFormatter.ofPattern("yyyyMMdd"))));
			} else if ("発送済".equals(status)) {
				sql.append(" AND s.sent_day = ? ");
				params.add(Date.valueOf(LocalDate.parse(date, DateTimeFormatter.ofPattern("yyyyMMdd"))));
			}
		}

		sql.append(" ORDER BY h.purchase_day DESC ");

		List<Map<String, Object>> rows = jdbcTemplate.queryForList(sql.toString(), params.toArray());

		// --- 購入IDごとにデータをグルーピング ---
		Map<Integer, SendListEntity> grouped = new LinkedHashMap<>();

		for (Map<String, Object> row : rows) {
			int purchaseId = ((Number) row.get("購入ID")).intValue();
			SendListEntity entity = grouped.get(purchaseId);

			if (entity == null) {
				entity = new SendListEntity();
				entity.setItems(new ArrayList<>());
				entity.setMemberPost((String) row.get("郵便番号"));
				entity.setMemberAddress((String) row.get("住所"));
				entity.setMemberPhone((String) row.get("電話番号"));
				entity.setMemberName((String) row.get("氏名"));
				entity.setPurchaseId(purchaseId);
				entity.setPurchaseDay((Date) row.get("購入日"));
				Object paymentObj = row.get("支払方法");
				int paymentValue;
				if (paymentObj instanceof Number) {
					paymentValue = ((Number) paymentObj).intValue();
				} else {
					paymentValue = Integer.parseInt(paymentObj.toString());
				}
				entity.setMemberPayment(paymentValue);
				entity.setUsedPointTotalAmount(((Number) row.get("請求金額")).intValue());
				entity.setSendScheduleDay((Date) row.get("発送予定年月日"));
				grouped.put(purchaseId, entity);
			}
			if (row.get("商品名") != null && row.get("数量") != null && row.get("購入価格") != null) {
				PurchaseItem item = new PurchaseItem();
				item.setProductName((String) row.get("商品名"));
				item.setPurchaseProductQuantity(((Number) row.get("数量")).intValue());
				item.setProductPrice(((Number) row.get("購入価格")).intValue());

				entity.getItems().add(item);
			}
		}

		return new ArrayList<>(grouped.values());
	}

	public void updateSentDay(List<Integer> purchaseIds, Date sentDate) {
		/*String sql = "UPDATE t_member_history SET sent_day = ? WHERE purchase_id = ?";*/
		String sql = "UPDATE t_product_send SET sent_day = ? WHERE purchase_id = ?";

		for (Integer id : purchaseIds) {
			jdbcTemplate.update(sql, sentDate, id);
		}
	}
}