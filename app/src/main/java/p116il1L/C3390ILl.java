package p116il1L;

import com.google.firebase.sessions.api.SessionSubscriber;
import lILi1lLl.iILLL1;
import p270I11.IiL;

/* JADX INFO: renamed from: il1L丨.IL丨丨l, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class C3390ILl implements SessionSubscriber {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final llI f30337IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final lIiI f30338ILil;

    public String IL1Iii(String str) {
        return this.f30338ILil.I1I(str);
    }

    public void ILil(String str) {
        this.f30338ILil.m10601iILLL1(str);
    }

    @Override // com.google.firebase.sessions.api.SessionSubscriber
    public SessionSubscriber.Name getSessionSubscriberName() {
        return SessionSubscriber.Name.CRASHLYTICS;
    }

    @Override // com.google.firebase.sessions.api.SessionSubscriber
    public boolean isDataCollectionEnabled() {
        return this.f30337IL1Iii.m10605IL();
    }

    public C3390ILl(llI lli2, IiL iiL) {
        this.f30337IL1Iii = lli2;
        this.f30338ILil = new lIiI(iiL);
    }

    @Override // com.google.firebase.sessions.api.SessionSubscriber
    public void onSessionChanged(SessionSubscriber.SessionDetails sessionDetails) {
        iILLL1.m12885lLi1LL().ILil("App Quality Sessions session changed: " + sessionDetails);
        this.f30338ILil.m10602lLi1LL(sessionDetails.getSessionId());
    }
}
