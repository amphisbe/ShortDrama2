package com.luck.picture.lib.basic;

import LIIiL.lIlii;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import com.luck.picture.lib.PictureSelectorFragment;
import com.luck.picture.lib.R$color;
import com.luck.picture.lib.R$layout;
import p026I1L.iILLL1;
import p026I1L.lLi1LL;
import p141iL.ILil;
import p159liIlil.I1I;
import p159liIlil.IL1Iii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class PictureSelectorSupporterActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public lLi1LL f7930ill;

    public void ILL() {
        int i;
        lLi1LL lli1ll = this.f7930ill;
        if (lli1ll == null || (i = lli1ll.f682lIII) == -2 || lli1ll.f21865ILil) {
            return;
        }
        ILil.m11142IL(this, i, lli1ll.f21874LL1IL);
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final void m7209lIiI() {
        IL1Iii.IL1Iii(this, PictureSelectorFragment.f27501I1IILIIL, PictureSelectorFragment.lILi1lLl());
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final void m7210il() {
        I1LI11.lLi1LL lli1llI1I = this.f7930ill.f665iI1L1Ll.I1I();
        int iM107iI1iI = lli1llI1I.m107iI1iI();
        int iM106LlLLL = lli1llI1I.m106LlLLL();
        boolean zM118li11 = lli1llI1I.m118li11();
        if (!lIlii.I1I(iM107iI1iI)) {
            iM107iI1iI = ContextCompat.getColor(this, R$color.ps_color_grey);
        }
        if (!lIlii.I1I(iM106LlLLL)) {
            iM106LlLLL = ContextCompat.getColor(this, R$color.ps_color_grey);
        }
        LiiLIiIL.IL1Iii.IL1Iii(this, iM107iI1iI, iM106LlLLL, zM118li11);
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final void m7208Ll1() {
        this.f7930ill = iILLL1.I1I().m1103IL();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        lLi1LL lli1llM1103IL = iILLL1.I1I().m1103IL();
        if (lli1llM1103IL != null) {
            super.attachBaseContext(I1I.IL1Iii(context, lli1llM1103IL.f682lIII, lli1llM1103IL.f21874LL1IL));
        } else {
            super.attachBaseContext(context);
        }
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        lLi1LL lli1ll = this.f7930ill;
        if (lli1ll != null) {
            overridePendingTransition(0, lli1ll.f665iI1L1Ll.Ilil().f21065ILil);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ILL();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m7208Ll1();
        m7210il();
        setContentView(R$layout.ps_activity_container);
        m7209lIiI();
    }
}
