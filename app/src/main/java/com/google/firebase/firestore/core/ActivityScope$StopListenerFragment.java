package com.google.firebase.firestore.core;

import android.app.Fragment;
import p027I1ii.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class ActivityScope$StopListenerFragment extends Fragment {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public ILil f7505ill = new ILil();

    @Override // android.app.Fragment
    public void onStop() {
        ILil iLil;
        super.onStop();
        synchronized (this.f7505ill) {
            iLil = this.f7505ill;
            this.f7505ill = new ILil();
        }
        iLil.IL1Iii();
    }
}
