package io.adjoe.sdk.internal;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import p139il1Li.L111;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class ILil {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final IL1Iii f30573I1I = new IL1Iii(null);

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final boolean f30574IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final List f30575ILil;

    public static final class IL1Iii {
        public IL1Iii() {
        }

        public /* synthetic */ IL1Iii(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x0096 A[PHI: r8
  0x0096: PHI (r8v10 io.adjoe.sdk.internal.TimedRewardMultiplierEvent$Status) = 
  (r8v4 io.adjoe.sdk.internal.TimedRewardMultiplierEvent$Status)
  (r8v5 io.adjoe.sdk.internal.TimedRewardMultiplierEvent$Status)
  (r8v6 io.adjoe.sdk.internal.TimedRewardMultiplierEvent$Status)
 binds: [B:20:0x0094, B:23:0x00a2, B:26:0x00af] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0098  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x00c8  */
        /* JADX WARN: Removed duplicated region for block: B:42:0x00de  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final io.adjoe.sdk.internal.ILil IL1Iii(org.json.JSONObject r18) throws org.json.JSONException {
            /*
                Method dump skipped, instruction units count: 251
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: io.adjoe.sdk.internal.ILil.IL1Iii.IL1Iii(org.json.JSONObject):io.adjoe.sdk.internal.ILil");
        }
    }

    public static final ILil IL1Iii(JSONObject jSONObject) {
        return f30573I1I.IL1Iii(jSONObject);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ILil)) {
            return false;
        }
        ILil iLil = (ILil) obj;
        return this.f30574IL1Iii == iLil.f30574IL1Iii && Intrinsics.areEqual(this.f30575ILil, iLil.f30575ILil);
    }

    public int hashCode() {
        return this.f30575ILil.hashCode() + (androidx.privacysandbox.ads.adservices.adid.IL1Iii.IL1Iii(this.f30574IL1Iii) * 31);
    }

    public ILil(boolean z, List events) {
        Intrinsics.checkNotNullParameter(events, "events");
        this.f30574IL1Iii = z;
        this.f30575ILil = events;
    }

    public String toString() {
        StringBuilder sbIL1Iii = L111.IL1Iii("TimedRewardMultiplierConfig(isPlaytimeWithMultiplier=");
        sbIL1Iii.append(this.f30574IL1Iii);
        sbIL1Iii.append(", events=");
        sbIL1Iii.append(this.f30575ILil);
        sbIL1Iii.append(')');
        return sbIL1Iii.toString();
    }
}
