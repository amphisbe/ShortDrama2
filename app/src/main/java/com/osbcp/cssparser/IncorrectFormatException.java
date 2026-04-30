package com.osbcp.cssparser;

import com.thinkup.core.common.n.mo;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class IncorrectFormatException extends Exception {
    private static final long serialVersionUID = 1;
    private final ErrorCode errorCode;

    public enum ErrorCode {
        FOUND_SEMICOLON_WHEN_READING_PROPERTY_NAME,
        FOUND_END_BRACKET_BEFORE_SEMICOLON,
        FOUND_COLON_WHEN_READING_SELECTOR_NAME,
        FOUND_COLON_WHILE_READING_VALUE
    }

    public IncorrectFormatException(ErrorCode errorCode, String str) {
        super(str + " Line number " + IL1Iii.f13859L11I + mo.ono);
        this.errorCode = errorCode;
    }

    public ErrorCode getErrorCode() {
        return this.errorCode;
    }
}
