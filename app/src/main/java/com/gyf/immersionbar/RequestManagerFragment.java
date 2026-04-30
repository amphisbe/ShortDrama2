package com.gyf.immersionbar;

import Ll11.IiL;
import Ll11.RunnableC1290il;
import android.app.Fragment;
import android.content.res.Configuration;
import android.os.Bundle;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class RequestManagerFragment extends Fragment {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public RunnableC1290il f7753ill;

    public IiL IL1Iii(Object obj) {
        if (this.f7753ill == null) {
            this.f7753ill = new RunnableC1290il(obj);
        }
        return this.f7753ill.ILil();
    }

    @Override // android.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        RunnableC1290il runnableC1290il = this.f7753ill;
        if (runnableC1290il != null) {
            runnableC1290il.I1I(getResources().getConfiguration());
        }
    }

    @Override // android.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        RunnableC1290il runnableC1290il = this.f7753ill;
        if (runnableC1290il != null) {
            runnableC1290il.m2479IL(configuration);
        }
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        RunnableC1290il runnableC1290il = this.f7753ill;
        if (runnableC1290il != null) {
            runnableC1290il.Ilil();
            this.f7753ill = null;
        }
    }

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        RunnableC1290il runnableC1290il = this.f7753ill;
        if (runnableC1290il != null) {
            runnableC1290il.m2480lLi1LL();
        }
    }
}
