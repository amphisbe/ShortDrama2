package io.adjoe.sdk.internal;

import java.util.Date;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p139il1Li.L111;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public final class TimedRewardMultiplierEvent {

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static final IL1Iii f15926L11I = new IL1Iii(null);

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final int f30598I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f30599IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final int f30600ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final Status f30601Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final String f15927IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final int f15928IiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final Date f15929iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final Date f15930lLi1LL;

    public static final class IL1Iii {
        public IL1Iii() {
        }

        public /* synthetic */ IL1Iii(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Status {
        public static final Status ACTIVE;
        public static final IL1Iii Companion;
        public static final Status FINISHED;
        public static final Status PENDING;
        private static final /* synthetic */ Status[] b;
        private static final /* synthetic */ EnumEntries c;
        private final String a;

        public static final class IL1Iii {
            public IL1Iii() {
            }

            public /* synthetic */ IL1Iii(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public static EnumEntries<Status> getEntries() {
            return c;
        }

        public static Status valueOf(String str) {
            return (Status) Enum.valueOf(Status.class, str);
        }

        public static Status[] values() {
            return (Status[]) b.clone();
        }

        static {
            Status status = new Status("ACTIVE", 0, "Active");
            ACTIVE = status;
            Status status2 = new Status("FINISHED", 1, "Finished");
            FINISHED = status2;
            Status status3 = new Status("PENDING", 2, "Pending");
            PENDING = status3;
            Status[] statusArr = {status, status2, status3};
            b = statusArr;
            c = EnumEntriesKt.enumEntries(statusArr);
            Companion = new IL1Iii(null);
        }

        public final String getValue() {
            return this.a;
        }

        private Status(String str, int i, String str2) {
            this.a = str2;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TimedRewardMultiplierEvent)) {
            return false;
        }
        TimedRewardMultiplierEvent timedRewardMultiplierEvent = (TimedRewardMultiplierEvent) obj;
        return Intrinsics.areEqual(this.f30599IL1Iii, timedRewardMultiplierEvent.f30599IL1Iii) && this.f30600ILil == timedRewardMultiplierEvent.f30600ILil && this.f30598I1I == timedRewardMultiplierEvent.f30598I1I && Intrinsics.areEqual(this.f15927IL, timedRewardMultiplierEvent.f15927IL) && this.f30601Ilil == timedRewardMultiplierEvent.f30601Ilil && Intrinsics.areEqual(this.f15930lLi1LL, timedRewardMultiplierEvent.f15930lLi1LL) && Intrinsics.areEqual(this.f15929iILLL1, timedRewardMultiplierEvent.f15929iILLL1) && this.f15928IiL == timedRewardMultiplierEvent.f15928IiL;
    }

    public int hashCode() {
        int iHashCode = (this.f15927IL.hashCode() + ((this.f30598I1I + ((this.f30600ILil + (this.f30599IL1Iii.hashCode() * 31)) * 31)) * 31)) * 31;
        Status status = this.f30601Ilil;
        int iHashCode2 = (iHashCode + (status == null ? 0 : status.hashCode())) * 31;
        Date date = this.f15930lLi1LL;
        int iHashCode3 = (iHashCode2 + (date == null ? 0 : date.hashCode())) * 31;
        Date date2 = this.f15929iILLL1;
        return this.f15928IiL + ((iHashCode3 + (date2 != null ? date2.hashCode() : 0)) * 31);
    }

    public TimedRewardMultiplierEvent(String eventName, int i, int i2, String description, Status status, Date date, Date date2, int i3) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(description, "description");
        this.f30599IL1Iii = eventName;
        this.f30600ILil = i;
        this.f30598I1I = i2;
        this.f15927IL = description;
        this.f30601Ilil = status;
        this.f15930lLi1LL = date;
        this.f15929iILLL1 = date2;
        this.f15928IiL = i3;
    }

    public String toString() {
        StringBuilder sbIL1Iii = L111.IL1Iii("TimedRewardMultiplierEvent(eventName=");
        sbIL1Iii.append(this.f30599IL1Iii);
        sbIL1Iii.append(", multiplierFactorPercentage=");
        sbIL1Iii.append(this.f30600ILil);
        sbIL1Iii.append(", multiplierLevels=");
        sbIL1Iii.append(this.f30598I1I);
        sbIL1Iii.append(", description=");
        sbIL1Iii.append(this.f15927IL);
        sbIL1Iii.append(", status=");
        sbIL1Iii.append(this.f30601Ilil);
        sbIL1Iii.append(", activatedAt=");
        sbIL1Iii.append(this.f15930lLi1LL);
        sbIL1Iii.append(", lastUsedAt=");
        sbIL1Iii.append(this.f15929iILLL1);
        sbIL1Iii.append(", usedLevels=");
        sbIL1Iii.append(this.f15928IiL);
        sbIL1Iii.append(')');
        return sbIL1Iii.toString();
    }
}
