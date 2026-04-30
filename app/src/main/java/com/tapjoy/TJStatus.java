package com.tapjoy;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public enum TJStatus {
    FALSE,
    TRUE,
    UNKNOWN;

    public static TJStatus valueOf(int i) {
        return i != 0 ? i != 1 ? UNKNOWN : TRUE : FALSE;
    }

    public Boolean getBoolean() {
        int i = j0.a[ordinal()];
        if (i == 1) {
            return Boolean.FALSE;
        }
        if (i != 2) {
            return null;
        }
        return Boolean.TRUE;
    }

    public int getValue() {
        int i = j0.a[ordinal()];
        if (i != 1) {
            return i != 2 ? 2 : 1;
        }
        return 0;
    }

    TJStatus() {
    }

    @Override // java.lang.Enum
    public String toString() {
        return String.valueOf(getValue());
    }
}
