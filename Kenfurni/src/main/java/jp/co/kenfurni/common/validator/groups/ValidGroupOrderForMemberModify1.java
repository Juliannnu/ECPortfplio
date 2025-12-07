package jp.co.kenfurni.common.validator.groups;

import jakarta.validation.GroupSequence;

/**
 * @author <<作成者>>
 * @version 1.0.0
 *
 */
@GroupSequence(value = {ValidGroupForMenberModify1.class, ValidGroupForMenberModify2.class})
public interface ValidGroupOrderForMemberModify1 { }
