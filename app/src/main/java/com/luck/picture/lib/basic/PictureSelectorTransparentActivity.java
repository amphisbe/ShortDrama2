package com.luck.picture.lib.basic;

import LIIiL.lIlii;
import LiiLIiIL.IL1Iii;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.luck.picture.lib.PictureOnlyCameraFragment;
import com.luck.picture.lib.PictureSelectorPreviewFragment;
import com.luck.picture.lib.PictureSelectorSystemFragment;
import com.luck.picture.lib.R$anim;
import com.luck.picture.lib.R$color;
import com.luck.picture.lib.R$layout;
import java.util.ArrayList;
import p026I1L.iILLL1;
import p026I1L.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class PictureSelectorTransparentActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public lLi1LL f7931ill;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    private void m7212il() {
        if (this.f7931ill.f665iI1L1Ll == null) {
            iILLL1.I1I().m1103IL();
        }
        I1LI11.lLi1LL lli1llI1I = this.f7931ill.f665iI1L1Ll.I1I();
        int iM107iI1iI = lli1llI1I.m107iI1iI();
        int iM106LlLLL = lli1llI1I.m106LlLLL();
        boolean zM118li11 = lli1llI1I.m118li11();
        if (!lIlii.I1I(iM107iI1iI)) {
            iM107iI1iI = ContextCompat.getColor(this, R$color.ps_color_grey);
        }
        if (!lIlii.I1I(iM106LlLLL)) {
            iM106LlLLL = ContextCompat.getColor(this, R$color.ps_color_grey);
        }
        IL1Iii.IL1Iii(this, iM107iI1iI, iM106LlLLL, zM118li11);
    }

    private void ILL() {
        this.f7931ill = iILLL1.I1I().m1103IL();
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    private void m7211ILl() {
        String str;
        Fragment fragmentM6980iil1;
        int intExtra = getIntent().getIntExtra("com.luck.picture.lib.mode_type_source", 0);
        if (intExtra == 1) {
            str = PictureSelectorSystemFragment.f7821LIl;
            fragmentM6980iil1 = PictureSelectorSystemFragment.m7091LL();
        } else if (intExtra == 2) {
            this.f7931ill.getClass();
            str = PictureSelectorPreviewFragment.f77871iIl;
            PictureSelectorPreviewFragment pictureSelectorPreviewFragmentM7041IiL = PictureSelectorPreviewFragment.m7041IiL();
            int intExtra2 = getIntent().getIntExtra("com.luck.picture.lib.current_preview_position", 0);
            ArrayList arrayList = new ArrayList(this.f7931ill.f21869L1li1);
            pictureSelectorPreviewFragmentM7041IiL.lILi1lLl(intExtra2, arrayList.size(), arrayList, getIntent().getBooleanExtra("com.luck.picture.lib.external_preview_display_delete", false));
            fragmentM6980iil1 = pictureSelectorPreviewFragmentM7041IiL;
        } else {
            str = PictureOnlyCameraFragment.f7771li11;
            fragmentM6980iil1 = PictureOnlyCameraFragment.m6980iil1();
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag(str);
        if (fragmentFindFragmentByTag != null) {
            supportFragmentManager.beginTransaction().remove(fragmentFindFragmentByTag).commitAllowingStateLoss();
        }
        p159liIlil.IL1Iii.ILil(supportFragmentManager, str, fragmentM6980iil1);
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final boolean m7213Ll1() {
        if (getIntent().getIntExtra("com.luck.picture.lib.mode_type_source", 0) != 2) {
            return false;
        }
        return true;
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        if (getIntent().getIntExtra("com.luck.picture.lib.mode_type_source", 0) == 2) {
            lLi1LL lli1ll = this.f7931ill;
            if (!lli1ll.f657LIll) {
                overridePendingTransition(0, lli1ll.f665iI1L1Ll.Ilil().f21065ILil);
                return;
            }
        }
        overridePendingTransition(0, R$anim.ps_anim_fade_out);
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final void m7214lIiI() {
        Window window = getWindow();
        window.setGravity(51);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.x = 0;
        attributes.y = 0;
        attributes.height = 1;
        attributes.width = 1;
        window.setAttributes(attributes);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ILL();
        m7212il();
        setContentView(R$layout.ps_empty);
        if (!m7213Ll1()) {
            m7214lIiI();
        }
        m7211ILl();
    }
}
