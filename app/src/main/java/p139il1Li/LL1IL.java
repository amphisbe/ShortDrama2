package p139il1Li;

import io.adjoe.core.net.k0;
import io.adjoe.sdk.PlaytimeParams;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class LL1IL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final Map f30812I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f30813IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final k0 f30814ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final PlaytimeParams f30815Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final Map f16585IL;

    public LL1IL(String name, k0 channel, Map extras, Map contexts, PlaytimeParams playtimeParams) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(extras, "extras");
        Intrinsics.checkNotNullParameter(contexts, "contexts");
        this.f30813IL1Iii = name;
        this.f30814ILil = channel;
        this.f30812I1I = extras;
        this.f16585IL = contexts;
        this.f30815Ilil = playtimeParams;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LL1IL)) {
            return false;
        }
        LL1IL ll1il = (LL1IL) obj;
        return Intrinsics.areEqual(this.f30813IL1Iii, ll1il.f30813IL1Iii) && this.f30814ILil == ll1il.f30814ILil && Intrinsics.areEqual(this.f30812I1I, ll1il.f30812I1I) && Intrinsics.areEqual(this.f16585IL, ll1il.f16585IL) && Intrinsics.areEqual(this.f30815Ilil, ll1il.f30815Ilil);
    }

    public final Map I1I() {
        return this.f30812I1I;
    }

    public final k0 IL1Iii() {
        return this.f30814ILil;
    }

    public final Map ILil() {
        return this.f16585IL;
    }

    public final PlaytimeParams Ilil() {
        return this.f30815Ilil;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final String m11090IL() {
        return this.f30813IL1Iii;
    }

    public final int hashCode() {
        int iHashCode = (this.f16585IL.hashCode() + ((this.f30812I1I.hashCode() + ((this.f30814ILil.hashCode() + (this.f30813IL1Iii.hashCode() * 31)) * 31)) * 31)) * 31;
        PlaytimeParams playtimeParams = this.f30815Ilil;
        return iHashCode + (playtimeParams == null ? 0 : playtimeParams.hashCode());
    }

    public final String toString() {
        StringBuilder sbIL1Iii = L111.IL1Iii("PlaytimeEvent(name=");
        sbIL1Iii.append(this.f30813IL1Iii);
        sbIL1Iii.append(", channel=");
        sbIL1Iii.append(this.f30814ILil);
        sbIL1Iii.append(", extras=");
        sbIL1Iii.append(this.f30812I1I);
        sbIL1Iii.append(", contexts=");
        sbIL1Iii.append(this.f16585IL);
        sbIL1Iii.append(", params=");
        sbIL1Iii.append(this.f30815Ilil);
        sbIL1Iii.append(')');
        return sbIL1Iii.toString();
    }

    public /* synthetic */ LL1IL(String str, k0 k0Var, Map map, Map map2, PlaytimeParams playtimeParams, int i) {
        this(str, (i & 2) != 0 ? k0.a : k0Var, (i & 4) != 0 ? MapsKt.emptyMap() : map, (i & 8) != 0 ? MapsKt.emptyMap() : map2, (i & 16) != 0 ? null : playtimeParams);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LL1IL(String name, k0 channel) {
        this(name, channel, MapsKt.emptyMap(), null, null, 24);
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(channel, "channel");
    }
}
