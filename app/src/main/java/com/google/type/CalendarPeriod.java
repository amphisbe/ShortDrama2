package com.google.type;

import com.google.protobuf.l1Lll;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public enum CalendarPeriod implements l1Lll.I1I {
    CALENDAR_PERIOD_UNSPECIFIED(0),
    DAY(1),
    WEEK(2),
    FORTNIGHT(3),
    MONTH(4),
    QUARTER(5),
    HALF(6),
    YEAR(7),
    UNRECOGNIZED(-1);

    public static final int CALENDAR_PERIOD_UNSPECIFIED_VALUE = 0;
    public static final int DAY_VALUE = 1;
    public static final int FORTNIGHT_VALUE = 3;
    public static final int HALF_VALUE = 6;
    public static final int MONTH_VALUE = 4;
    public static final int QUARTER_VALUE = 5;
    public static final int WEEK_VALUE = 2;
    public static final int YEAR_VALUE = 7;
    private static final l1Lll.IL internalValueMap = new l1Lll.IL() { // from class: com.google.type.CalendarPeriod.IL1Iii
        @Override // com.google.protobuf.l1Lll.IL
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public CalendarPeriod findValueByNumber(int i) {
            return CalendarPeriod.forNumber(i);
        }
    };
    private final int value;

    public static final class ILil implements l1Lll.lLi1LL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final l1Lll.lLi1LL f27483IL1Iii = new ILil();

        @Override // com.google.protobuf.l1Lll.lLi1LL
        public boolean isInRange(int i) {
            if (CalendarPeriod.forNumber(i) != null) {
                return true;
            }
            return false;
        }
    }

    public static l1Lll.IL internalGetValueMap() {
        return internalValueMap;
    }

    public static l1Lll.lLi1LL internalGetVerifier() {
        return ILil.f27483IL1Iii;
    }

    @Deprecated
    public static CalendarPeriod valueOf(int i) {
        return forNumber(i);
    }

    @Override // com.google.protobuf.l1Lll.I1I
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    CalendarPeriod(int i) {
        this.value = i;
    }

    public static CalendarPeriod forNumber(int i) {
        switch (i) {
            case 0:
                return CALENDAR_PERIOD_UNSPECIFIED;
            case 1:
                return DAY;
            case 2:
                return WEEK;
            case 3:
                return FORTNIGHT;
            case 4:
                return MONTH;
            case 5:
                return QUARTER;
            case 6:
                return HALF;
            case 7:
                return YEAR;
            default:
                return null;
        }
    }
}
