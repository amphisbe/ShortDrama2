package com.google.api;

import com.google.protobuf.l1Lll;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public enum FieldBehavior implements l1Lll.I1I {
    FIELD_BEHAVIOR_UNSPECIFIED(0),
    OPTIONAL(1),
    REQUIRED(2),
    OUTPUT_ONLY(3),
    INPUT_ONLY(4),
    IMMUTABLE(5),
    UNRECOGNIZED(-1);

    public static final int FIELD_BEHAVIOR_UNSPECIFIED_VALUE = 0;
    public static final int IMMUTABLE_VALUE = 5;
    public static final int INPUT_ONLY_VALUE = 4;
    public static final int OPTIONAL_VALUE = 1;
    public static final int OUTPUT_ONLY_VALUE = 3;
    public static final int REQUIRED_VALUE = 2;
    private static final l1Lll.IL internalValueMap = new l1Lll.IL() { // from class: com.google.api.FieldBehavior.IL1Iii
        @Override // com.google.protobuf.l1Lll.IL
        public FieldBehavior findValueByNumber(int i) {
            return FieldBehavior.forNumber(i);
        }
    };
    private final int value;

    public static final class ILil implements l1Lll.lLi1LL {
        static final l1Lll.lLi1LL INSTANCE = new ILil();

        private ILil() {
        }

        @Override // com.google.protobuf.l1Lll.lLi1LL
        public boolean isInRange(int i) {
            if (FieldBehavior.forNumber(i) != null) {
                return true;
            }
            return false;
        }
    }

    public static FieldBehavior forNumber(int i) {
        if (i == 0) {
            return FIELD_BEHAVIOR_UNSPECIFIED;
        }
        if (i == 1) {
            return OPTIONAL;
        }
        if (i == 2) {
            return REQUIRED;
        }
        if (i == 3) {
            return OUTPUT_ONLY;
        }
        if (i == 4) {
            return INPUT_ONLY;
        }
        if (i != 5) {
            return null;
        }
        return IMMUTABLE;
    }

    public static l1Lll.IL internalGetValueMap() {
        return internalValueMap;
    }

    public static l1Lll.lLi1LL internalGetVerifier() {
        return ILil.INSTANCE;
    }

    @Deprecated
    public static FieldBehavior valueOf(int i) {
        return forNumber(i);
    }

    @Override // com.google.protobuf.l1Lll.I1I
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    FieldBehavior(int i) {
        this.value = i;
    }
}
