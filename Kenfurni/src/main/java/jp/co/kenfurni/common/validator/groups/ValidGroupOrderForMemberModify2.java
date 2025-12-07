/**
 * ------------------------------------------------------------------------------
 * システム名　　　：kenfurni
 * プログラム和名　：KEN Interior Shop
 * プログラム名　　：<<ValidGroupOrderForMemberModify2>>
 * 概要　　　　　　：`ValidGroupForMenberModify3`、`ValidGroupForMenberModify4`の順でバリデーションを行うインターフェース
 *
 * <変更履歴>
 * 変更日・変更者　：2025/06/26 作成者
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
@GroupSequence(value = {ValidGroupForMenberModify3.class, ValidGroupForMenberModify4.class})
public interface ValidGroupOrderForMemberModify2 { }
