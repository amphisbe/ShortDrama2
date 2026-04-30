package com.gyf.immersionbar;

import Ll11.IiL;
import Ll11.RunnableC1290il;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.fragment.app.Fragment;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class SupportRequestManagerFragment extends Fragment {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public RunnableC1290il f7754ill;

    public IiL ILil(Object obj) {
        if (this.f7754ill == null) {
            this.f7754ill = new RunnableC1290il(obj);
        }
        return this.f7754ill.ILil();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        RunnableC1290il runnableC1290il = this.f7754ill;
        if (runnableC1290il != null) {
            runnableC1290il.I1I(getResources().getConfiguration());
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        RunnableC1290il runnableC1290il = this.f7754ill;
        if (runnableC1290il != null) {
            runnableC1290il.m2479IL(configuration);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        RunnableC1290il runnableC1290il = this.f7754ill;
        if (runnableC1290il != null) {
            runnableC1290il.Ilil();
            this.f7754ill = null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        RunnableC1290il runnableC1290il = this.f7754ill;
        if (runnableC1290il != null) {
            runnableC1290il.m2480lLi1LL();
        }
    }
}
