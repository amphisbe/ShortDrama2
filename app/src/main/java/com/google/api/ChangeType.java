package com.google.api;

import com.google.protobuf.l1Lll;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public enum ChangeType implements l1Lll.I1I {
    CHANGE_TYPE_UNSPECIFIED(0),
    ADDED(1),
    REMOVED(2),
    MODIFIED(3),
    UNRECOGNIZED(-1);

    public static final int ADDED_VALUE = 1;
    public static final int CHANGE_TYPE_UNSPECIFIED_VALUE = 0;
    public static final int MODIFIED_VALUE = 3;
    public static final int REMOVED_VALUE = 2;
    private static final l1Lll.IL internalValueMap = new l1Lll.IL() { // from class: com.google.api.ChangeType.IL1Iii
        @Override // com.google.protobuf.l1Lll.IL
        public ChangeType findValueByNumber(int i) {
            return ChangeType.forNumber(i);
        }
    };
    private final int value;

    public static final class ILil implements l1Lll.lLi1LL {
        static final l1Lll.lLi1LL INSTANCE = new ILil();

        private ILil() {
        }

        @Override // com.google.protobuf.l1Lll.lLi1LL
        public boolean isInRange(int i) {
            if (ChangeType.forNumber(i) != null) {
                return true;
            }
            return false;
        }
    }

    public static ChangeType forNumber(int i) {
        if (i == 0) {
            return CHANGE_TYPE_UNSPECIFIED;
        }
        if (i == 1) {
            return ADDED;
        }
        if (i == 2) {
            return REMOVED;
        }
        if (i != 3) {
            return null;
        }
        return MODIFIED;
    }

    public static l1Lll.IL internalGetValueMap() {
        return internalValueMap;
    }

    public static l1Lll.lLi1LL internalGetVerifier() {
        return ILil.INSTANCE;
    }

    @Deprecated
    public static ChangeType valueOf(int i) {
        return forNumber(i);
    }

    @Override // com.google.protobuf.l1Lll.I1I
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    ChangeType(int i) {
        this.value = i;
    }
}
