package org.greenrobot.eventbus.util;

import LIl.LlLI1;
import android.os.Bundle;
import androidx.fragment.app.Fragment;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class ErrorDialogManager$SupportManagerFragment extends Fragment {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public LlLI1 f18888ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public boolean f18889;

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        this.f18888ill.m2029Ll1(this);
        super.onPause();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.f18889) {
            this.f18889 = false;
            return;
        }
        throw null;
    }
}
