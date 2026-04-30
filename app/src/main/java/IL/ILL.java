package il;

import android.os.Bundle;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.safedk.android.analytics.events.CrashEvent;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class ILL implements AppMeasurementSdk.OnEventListener {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final /* synthetic */ Ll1 f30313IL1Iii;

    public ILL(Ll1 ll1) {
        this.f30313IL1Iii = ll1;
    }

    @Override // com.google.android.gms.measurement.api.AppMeasurementSdk.OnEventListener, com.google.android.gms.measurement.internal.zzjl
    public final void onEvent(String str, String str2, Bundle bundle, long j) {
        if (this.f30313IL1Iii.f30318IL1Iii.contains(str2)) {
            Bundle bundle2 = new Bundle();
            bundle2.putString(CrashEvent.f, L11I.IL1Iii(str2));
            this.f30313IL1Iii.f30319ILil.IL1Iii(2, bundle2);
        }
    }
}
