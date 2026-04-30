package io.adjoe.sdk;

import com.bytedance.sdk.openadsdk.api.PAGMUserInfoForSegment;
import java.util.Calendar;
import java.util.Date;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class PlaytimeUserProfile {

    @NotNull
    public static final Companion Companion = new Companion(null);

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final PlaytimeGender f30548IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Date f30549ILil;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PlaytimeGender getGenderFromBackendResponse(@Nullable String str) {
            return Intrinsics.areEqual(str, PAGMUserInfoForSegment.GENDER_FEMALE) ? PlaytimeGender.FEMALE : Intrinsics.areEqual(str, PAGMUserInfoForSegment.GENDER_MALE) ? PlaytimeGender.MALE : PlaytimeGender.UNKNOWN;
        }
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PlaytimeGender.values().length];
            try {
                iArr[PlaytimeGender.MALE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PlaytimeGender.FEMALE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public final String getBackendGender() {
        PlaytimeGender playtimeGender = this.f30548IL1Iii;
        int i = playtimeGender == null ? -1 : WhenMappings.$EnumSwitchMapping$0[playtimeGender.ordinal()];
        return i != 1 ? i != 2 ? "unknown" : PAGMUserInfoForSegment.GENDER_FEMALE : PAGMUserInfoForSegment.GENDER_MALE;
    }

    @Nullable
    public final Date getBirthday() {
        if (this.f30549ILil == null) {
            return null;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(this.f30549ILil);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTime();
    }

    public PlaytimeUserProfile(@Nullable PlaytimeGender playtimeGender, @Nullable Date date) {
        this.f30548IL1Iii = playtimeGender;
        this.f30549ILil = date;
    }
}
