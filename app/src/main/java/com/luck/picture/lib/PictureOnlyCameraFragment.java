package com.luck.picture.lib;

import ILiL.I1I;
import ILiL.ILil;
import LIIiL.iIi1;
import LIIiL.lIiI;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.luck.picture.lib.basic.PictureCommonFragment;
import com.luck.picture.lib.entity.LocalMedia;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class PictureOnlyCameraFragment extends PictureCommonFragment {

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public static final String f7771li11 = "PictureOnlyCameraFragment";

    public class IL1Iii implements I1I {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ String[] f27499IL1Iii;

        public IL1Iii(String[] strArr) {
            this.f27499IL1Iii = strArr;
        }

        @Override // ILiL.I1I
        public void IL1Iii() {
            PictureOnlyCameraFragment.this.m7172LIll(this.f27499IL1Iii);
        }

        @Override // ILiL.I1I
        public void onGranted() {
            PictureOnlyCameraFragment.this.m7186lIIiIlL();
        }
    }

    @Override // com.luck.picture.lib.basic.PictureCommonFragment
    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public void mo6981ill(String[] strArr) {
        m7181iILilI(false, null);
        this.f7920LlIl.getClass();
        boolean zI1I = ILiL.IL1Iii.I1I(getContext());
        if (!lIiI.m1928lLi1LL()) {
            zI1I = ILiL.IL1Iii.m338il(getContext());
        }
        if (zI1I) {
            m7186lIIiIlL();
        } else {
            if (!ILiL.IL1Iii.I1I(getContext())) {
                iIi1.I1I(getContext(), getString(R$string.ps_camera));
            } else if (!ILiL.IL1Iii.m338il(getContext())) {
                iIi1.I1I(getContext(), getString(R$string.ps_jurisdiction));
            }
            mo7074LlLiLL();
        }
        ILil.f21369IL1Iii = new String[0];
    }

    @Override // com.luck.picture.lib.basic.PictureCommonFragment
    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public void mo6982lIII(LocalMedia localMedia) {
        if (m7188lIlii(localMedia, false) == 0) {
            m7171L111();
        } else {
            mo7074LlLiLL();
        }
    }

    /* JADX INFO: renamed from: iil1丨, reason: contains not printable characters */
    public static PictureOnlyCameraFragment m6980iil1() {
        return new PictureOnlyCameraFragment();
    }

    @Override // com.luck.picture.lib.basic.PictureCommonFragment
    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public int mo6983iILLl() {
        return R$layout.ps_empty;
    }

    @Override // com.luck.picture.lib.basic.PictureCommonFragment, androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == 0) {
            mo7074LlLiLL();
        }
    }

    @Override // com.luck.picture.lib.basic.PictureCommonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (bundle == null) {
            if (lIiI.m1928lLi1LL()) {
                m7186lIIiIlL();
            } else {
                String[] strArr = {"android.permission.WRITE_EXTERNAL_STORAGE"};
                ILiL.IL1Iii.ILil().m340lIiI(this, strArr, new IL1Iii(strArr));
            }
        }
    }
}
