package com.novelah.util.rxActivity;

import android.app.Activity;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import com.safedk.android.utils.Logger;
import p018Il1Ll1.I1I;
import p018Il1Ll1.IL1Iii;
import p018Il1Ll1.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class V4Fragment extends Fragment {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public IL1Iii f13104ill;

    public static void safedk_Fragment_startActivityForResult_6fd6bf7695baae8f1a141a4d4340bbe1(Fragment p0, Intent p1, int p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroidx/fragment/app/Fragment;->startActivityForResult(Landroid/content/Intent;I)V");
        if (p1 == null) {
            return;
        }
        p0.startActivityForResult(p1, p2);
    }

    public void ILil(IL1Iii iL1Iii) {
        this.f13104ill = iL1Iii;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        IL1Iii iL1Iii = this.f13104ill;
        I1I.IL1Iii(new ILil(intent, iL1Iii != null ? iL1Iii.f21721ILil : 0, i2));
        this.f13104ill = null;
        getActivity().getSupportFragmentManager().beginTransaction().detach(this).commit();
        super.onActivityResult(i, i2, intent);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        IL1Iii iL1Iii = this.f13104ill;
        if (iL1Iii != null) {
            safedk_Fragment_startActivityForResult_6fd6bf7695baae8f1a141a4d4340bbe1(this, iL1Iii.f21720IL1Iii, 0);
        }
    }
}
