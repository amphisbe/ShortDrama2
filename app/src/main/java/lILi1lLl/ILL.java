package lILi1lLl;

import Ilii.ILil;
import com.google.firebase.crashlytics.internal.CrashlyticsRemoteConfigListener;
import p044LI1l.C1248ILl;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class ILL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Ilii.ILil f31056IL1Iii;

    public void ILil(C1248ILl c1248ILl) {
        if (c1248ILl == null) {
            iILLL1.m12885lLi1LL().ILL("Didn't successfully register with UserMetadata for rollouts listener");
        } else {
            final CrashlyticsRemoteConfigListener crashlyticsRemoteConfigListener = new CrashlyticsRemoteConfigListener(c1248ILl);
            this.f31056IL1Iii.IL1Iii(new ILil.IL1Iii() { // from class: lILi1lLl.丨il
                @Override // Ilii.ILil.IL1Iii
                public final void IL1Iii(Ilii.I1I i1i) {
                    ILL.IL1Iii(crashlyticsRemoteConfigListener, i1i);
                }
            });
        }
    }

    public ILL(Ilii.ILil iLil) {
        this.f31056IL1Iii = iLil;
    }

    public static /* synthetic */ void IL1Iii(CrashlyticsRemoteConfigListener crashlyticsRemoteConfigListener, Ilii.I1I i1i) {
        androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(i1i.get());
        throw null;
    }
}
