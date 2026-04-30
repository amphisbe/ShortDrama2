package LLlIiil;

import com.google.firebase.auth.FirebaseAuth;
import java.util.Iterator;

/* JADX INFO: renamed from: LLlIiil.l1IIi1丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class l1IIi1 implements Runnable {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final /* synthetic */ FirebaseAuth f1673ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final /* synthetic */ p228LillIL.ILil f1674;

    public l1IIi1(FirebaseAuth firebaseAuth, p228LillIL.ILil iLil) {
        this.f1673ill = firebaseAuth;
        this.f1674 = iLil;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Iterator it = this.f1673ill.f26754I1I.iterator();
        while (it.hasNext()) {
            ((p017IiLi.IL1Iii) it.next()).IL1Iii(this.f1674);
        }
        Iterator it2 = this.f1673ill.f26757ILil.iterator();
        if (it2.hasNext()) {
            androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(it2.next());
            throw null;
        }
    }
}
