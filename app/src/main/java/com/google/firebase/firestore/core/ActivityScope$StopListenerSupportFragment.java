package com.google.firebase.firestore.core;

import androidx.fragment.app.Fragment;
import p027I1ii.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class ActivityScope$StopListenerSupportFragment extends Fragment {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public ILil f7506ill = new ILil();

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        ILil iLil;
        super.onStop();
        synchronized (this.f7506ill) {
            iLil = this.f7506ill;
            this.f7506ill = new ILil();
        }
        iLil.IL1Iii();
    }
}
