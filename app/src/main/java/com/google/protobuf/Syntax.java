package com.google.protobuf;

import com.google.protobuf.l1Lll;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public enum Syntax implements l1Lll.I1I {
    SYNTAX_PROTO2(0),
    SYNTAX_PROTO3(1),
    SYNTAX_EDITIONS(2),
    UNRECOGNIZED(-1);

    public static final int SYNTAX_EDITIONS_VALUE = 2;
    public static final int SYNTAX_PROTO2_VALUE = 0;
    public static final int SYNTAX_PROTO3_VALUE = 1;
    private static final l1Lll.IL internalValueMap = new l1Lll.IL() { // from class: com.google.protobuf.Syntax.IL1Iii
        @Override // com.google.protobuf.l1Lll.IL
        public Syntax findValueByNumber(int i) {
            return Syntax.forNumber(i);
        }
    };
    private final int value;

    public static final class ILil implements l1Lll.lLi1LL {
        static final l1Lll.lLi1LL INSTANCE = new ILil();

        private ILil() {
        }

        @Override // com.google.protobuf.l1Lll.lLi1LL
        public boolean isInRange(int i) {
            if (Syntax.forNumber(i) != null) {
                return true;
            }
            return false;
        }
    }

    public static Syntax forNumber(int i) {
        if (i == 0) {
            return SYNTAX_PROTO2;
        }
        if (i == 1) {
            return SYNTAX_PROTO3;
        }
        if (i != 2) {
            return null;
        }
        return SYNTAX_EDITIONS;
    }

    public static l1Lll.IL internalGetValueMap() {
        return internalValueMap;
    }

    public static l1Lll.lLi1LL internalGetVerifier() {
        return ILil.INSTANCE;
    }

    @Deprecated
    public static Syntax valueOf(int i) {
        return forNumber(i);
    }

    @Override // com.google.protobuf.l1Lll.I1I
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    Syntax(int i) {
        this.value = i;
    }
}
