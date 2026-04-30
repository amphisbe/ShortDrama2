package com.novelah.util.rxActivity;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import com.safedk.android.utils.Logger;
import p018Il1Ll1.I1I;
import p018Il1Ll1.IL1Iii;
import p018Il1Ll1.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class AppFragment extends Fragment {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public IL1Iii f13103ill;

    public static void safedk_Fragment_startActivityForResult_217cff818a3a1b3aacc309b44c0675e4(Fragment p0, Intent p1, int p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Fragment;->startActivityForResult(Landroid/content/Intent;I)V");
        if (p1 == null) {
            return;
        }
        p0.startActivityForResult(p1, p2);
    }

    public void IL1Iii(IL1Iii iL1Iii) {
        this.f13103ill = iL1Iii;
    }

    @Override // android.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        IL1Iii iL1Iii = this.f13103ill;
        I1I.IL1Iii(new ILil(intent, iL1Iii != null ? iL1Iii.f21721ILil : 0, i2));
        this.f13103ill = null;
        getActivity().getFragmentManager().beginTransaction().detach(this).commit();
        super.onActivityResult(i, i2, intent);
    }

    @Override // android.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        IL1Iii iL1Iii = this.f13103ill;
        if (iL1Iii != null) {
            safedk_Fragment_startActivityForResult_217cff818a3a1b3aacc309b44c0675e4(this, iL1Iii.f21720IL1Iii, 0);
        }
    }
}
