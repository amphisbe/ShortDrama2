package io.adjoe.sdk;

import androidx.collection.IL1Iii;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p139il1Li.L111;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class PlaytimeEvent {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f30534IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final long f30535ILil;

    public static /* synthetic */ PlaytimeEvent copy$default(PlaytimeEvent playtimeEvent, String str, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = playtimeEvent.f30534IL1Iii;
        }
        if ((i & 2) != 0) {
            j = playtimeEvent.f30535ILil;
        }
        return playtimeEvent.copy(str, j);
    }

    @NotNull
    public final String component1() {
        return this.f30534IL1Iii;
    }

    public final long component2() {
        return this.f30535ILil;
    }

    @NotNull
    public final PlaytimeEvent copy(@NotNull String name, long j) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new PlaytimeEvent(name, j);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PlaytimeEvent)) {
            return false;
        }
        PlaytimeEvent playtimeEvent = (PlaytimeEvent) obj;
        return Intrinsics.areEqual(this.f30534IL1Iii, playtimeEvent.f30534IL1Iii) && this.f30535ILil == playtimeEvent.f30535ILil;
    }

    public int hashCode() {
        return IL1Iii.IL1Iii(this.f30535ILil) + (this.f30534IL1Iii.hashCode() * 31);
    }

    public PlaytimeEvent(@NotNull String name, long j) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.f30534IL1Iii = name;
        this.f30535ILil = j;
    }

    @NotNull
    public final String getName() {
        return this.f30534IL1Iii;
    }

    public final long getOccurredAt() {
        return this.f30535ILil;
    }

    @NotNull
    public String toString() {
        StringBuilder sbIL1Iii = L111.IL1Iii("PlaytimeEvent(name=");
        sbIL1Iii.append(this.f30534IL1Iii);
        sbIL1Iii.append(", occurredAt=");
        sbIL1Iii.append(this.f30535ILil);
        sbIL1Iii.append(')');
        return sbIL1Iii.toString();
    }
}
