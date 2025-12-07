/**
 * ------------------------------------------------------------------------------
 * 
 *
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：<<ValidGroupOrder>>
 * 概要　　　　　　：`ValidGroup1`、`ValidGroup2`の順でバリデーションを行うインターフェース
 *
 * <変更履歴>
 * 変更日・変更者　：2025/06/09 作成者瀬浪
 * 変更内容　　　　：初版作成
 * ------------------------------------------------------------------------------
 */
package jp.co.kenfurni.staff.common.validator.groups;

import jakarta.validation.GroupSequence;

@GroupSequence(value = {ValidGroup2.class,ValidGroup3.class})
public interface ValidGroupOrder2 { }
