package com.google.protobuf;

import com.google.protobuf.l1Lll;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public enum NullValue implements l1Lll.I1I {
    NULL_VALUE(0),
    UNRECOGNIZED(-1);

    public static final int NULL_VALUE_VALUE = 0;
    private static final l1Lll.IL internalValueMap = new l1Lll.IL() { // from class: com.google.protobuf.NullValue.IL1Iii
        @Override // com.google.protobuf.l1Lll.IL
        public NullValue findValueByNumber(int i) {
            return NullValue.forNumber(i);
        }
    };
    private final int value;

    public static final class ILil implements l1Lll.lLi1LL {
        static final l1Lll.lLi1LL INSTANCE = new ILil();

        private ILil() {
        }

        @Override // com.google.protobuf.l1Lll.lLi1LL
        public boolean isInRange(int i) {
            if (NullValue.forNumber(i) != null) {
                return true;
            }
            return false;
        }
    }

    public static NullValue forNumber(int i) {
        if (i != 0) {
            return null;
        }
        return NULL_VALUE;
    }

    public static l1Lll.IL internalGetValueMap() {
        return internalValueMap;
    }

    public static l1Lll.lLi1LL internalGetVerifier() {
        return ILil.INSTANCE;
    }

    @Deprecated
    public static NullValue valueOf(int i) {
        return forNumber(i);
    }

    @Override // com.google.protobuf.l1Lll.I1I
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    NullValue(int i) {
        this.value = i;
    }
}
