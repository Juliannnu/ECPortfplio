/**
 * ------------------------------------------------------------------------------
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：<<ValidGroupOrder>>
 * 概要　　　　　　：`ValidGroup1`、`ValidGroup2`、`ValidGroup3`の順でバリデーションを行うインターフェース
 *
 * <変更履歴>
 * 変更日・変更者　：2025/06/09 作成者
 * 変更内容　　　　：初版作成
 * ------------------------------------------------------------------------------
 */
package jp.co.kenfurni.common.validator.groups;

import jakarta.validation.GroupSequence;

/**
 * @author <<作成者>>
 * @version 1.0.0
 *
 */
@GroupSequence(value = {ValidGroup1.class, ValidGroup2.class, ValidGroup3.class})
public interface ValidGroupOrder { }
