package com.luck.picture.lib;

import LIIiL.iIi1;
import LIIiL.lIiI;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.View;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContract;
import com.luck.picture.lib.basic.PictureCommonFragment;
import com.luck.picture.lib.entity.LocalMedia;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class PictureSelectorSystemFragment extends PictureCommonFragment {

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public static final String f7821LIl = "PictureSelectorSystemFragment";

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public ActivityResultLauncher f27566i1;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public ActivityResultLauncher f27567iIilII1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public ActivityResultLauncher f7822ili11;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public ActivityResultLauncher f7823li11;

    public class I1I extends ActivityResultContract {
        public I1I() {
        }

        @Override // androidx.activity.result.contract.ActivityResultContract
        public Intent createIntent(Context context, String str) {
            Intent intent = new Intent("android.intent.action.PICK");
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
            intent.setType(str);
            return intent;
        }

        @Override // androidx.activity.result.contract.ActivityResultContract
        public List parseResult(int i, Intent intent) {
            ArrayList arrayList = new ArrayList();
            if (intent != null) {
                if (intent.getClipData() != null) {
                    ClipData clipData = intent.getClipData();
                    int itemCount = clipData.getItemCount();
                    for (int i2 = 0; i2 < itemCount; i2++) {
                        arrayList.add(clipData.getItemAt(i2).getUri());
                    }
                } else if (intent.getData() != null) {
                    arrayList.add(intent.getData());
                }
            }
            return arrayList;
        }
    }

    public class IL1Iii implements ActivityResultCallback {
        public IL1Iii() {
        }

        @Override // androidx.activity.result.ActivityResultCallback
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public void onActivityResult(Uri uri) throws Throwable {
            if (uri == null) {
                PictureSelectorSystemFragment.this.mo7074LlLiLL();
                return;
            }
            LocalMedia localMediaM7191lLi1LL = PictureSelectorSystemFragment.this.m7191lLi1LL(uri.toString());
            localMediaM7191lLi1LL.LII(lIiI.m1928lLi1LL() ? localMediaM7191lLi1LL.m7240lIII() : localMediaM7191lLi1LL.m7254LLlI1());
            if (PictureSelectorSystemFragment.this.m7188lIlii(localMediaM7191lLi1LL, false) == 0) {
                PictureSelectorSystemFragment.this.m7171L111();
            } else {
                PictureSelectorSystemFragment.this.mo7074LlLiLL();
            }
        }
    }

    public class ILil implements ILiL.I1I {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ String[] f27570IL1Iii;

        public ILil(String[] strArr) {
            this.f27570IL1Iii = strArr;
        }

        @Override // ILiL.I1I
        public void IL1Iii() {
            PictureSelectorSystemFragment.this.m7172LIll(this.f27570IL1Iii);
        }

        @Override // ILiL.I1I
        public void onGranted() {
            PictureSelectorSystemFragment.this.m7102IL1iLI();
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.PictureSelectorSystemFragment$I丨L, reason: invalid class name */
    public class IL implements ActivityResultCallback {
        public IL() {
        }

        @Override // androidx.activity.result.ActivityResultCallback
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public void onActivityResult(List list) throws Throwable {
            if (list == null || list.size() == 0) {
                PictureSelectorSystemFragment.this.mo7074LlLiLL();
                return;
            }
            for (int i = 0; i < list.size(); i++) {
                LocalMedia localMediaM7191lLi1LL = PictureSelectorSystemFragment.this.m7191lLi1LL(((Uri) list.get(i)).toString());
                localMediaM7191lLi1LL.LII(lIiI.m1928lLi1LL() ? localMediaM7191lLi1LL.m7240lIII() : localMediaM7191lLi1LL.m7254LLlI1());
                PictureSelectorSystemFragment.this.f7920LlIl.I1I(localMediaM7191lLi1LL);
            }
            PictureSelectorSystemFragment.this.m7171L111();
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.PictureSelectorSystemFragment$I丨iL, reason: invalid class name */
    public class IiL extends ActivityResultContract {
        public IiL() {
        }

        @Override // androidx.activity.result.contract.ActivityResultContract
        public Intent createIntent(Context context, String str) {
            Intent intent = TextUtils.equals("video/*", str) ? new Intent("android.intent.action.PICK", MediaStore.Video.Media.EXTERNAL_CONTENT_URI) : TextUtils.equals("audio/*", str) ? new Intent("android.intent.action.PICK", MediaStore.Audio.Media.EXTERNAL_CONTENT_URI) : new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
            return intent;
        }

        @Override // androidx.activity.result.contract.ActivityResultContract
        public List parseResult(int i, Intent intent) {
            ArrayList arrayList = new ArrayList();
            if (intent != null) {
                if (intent.getClipData() != null) {
                    ClipData clipData = intent.getClipData();
                    int itemCount = clipData.getItemCount();
                    for (int i2 = 0; i2 < itemCount; i2++) {
                        arrayList.add(clipData.getItemAt(i2).getUri());
                    }
                } else if (intent.getData() != null) {
                    arrayList.add(intent.getData());
                }
            }
            return arrayList;
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.PictureSelectorSystemFragment$L丨1丨1丨I, reason: invalid class name */
    public class L11I implements ActivityResultCallback {
        public L11I() {
        }

        @Override // androidx.activity.result.ActivityResultCallback
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public void onActivityResult(List list) throws Throwable {
            if (list == null || list.size() == 0) {
                PictureSelectorSystemFragment.this.mo7074LlLiLL();
                return;
            }
            for (int i = 0; i < list.size(); i++) {
                LocalMedia localMediaM7191lLi1LL = PictureSelectorSystemFragment.this.m7191lLi1LL(((Uri) list.get(i)).toString());
                localMediaM7191lLi1LL.LII(lIiI.m1928lLi1LL() ? localMediaM7191lLi1LL.m7240lIII() : localMediaM7191lLi1LL.m7254LLlI1());
                PictureSelectorSystemFragment.this.f7920LlIl.I1I(localMediaM7191lLi1LL);
            }
            PictureSelectorSystemFragment.this.m7171L111();
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.PictureSelectorSystemFragment$iI丨LLL1, reason: invalid class name */
    public class iILLL1 implements ActivityResultCallback {
        public iILLL1() {
        }

        @Override // androidx.activity.result.ActivityResultCallback
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public void onActivityResult(Uri uri) throws Throwable {
            if (uri == null) {
                PictureSelectorSystemFragment.this.mo7074LlLiLL();
                return;
            }
            LocalMedia localMediaM7191lLi1LL = PictureSelectorSystemFragment.this.m7191lLi1LL(uri.toString());
            localMediaM7191lLi1LL.LII(lIiI.m1928lLi1LL() ? localMediaM7191lLi1LL.m7240lIII() : localMediaM7191lLi1LL.m7254LLlI1());
            if (PictureSelectorSystemFragment.this.m7188lIlii(localMediaM7191lLi1LL, false) == 0) {
                PictureSelectorSystemFragment.this.m7171L111();
            } else {
                PictureSelectorSystemFragment.this.mo7074LlLiLL();
            }
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.PictureSelectorSystemFragment$l丨Li1LL, reason: invalid class name */
    public class lLi1LL extends ActivityResultContract {
        public lLi1LL() {
        }

        @Override // androidx.activity.result.contract.ActivityResultContract
        public Intent createIntent(Context context, String str) {
            Intent intent = new Intent("android.intent.action.PICK");
            intent.setType(str);
            return intent;
        }

        @Override // androidx.activity.result.contract.ActivityResultContract
        public Uri parseResult(int i, Intent intent) {
            if (intent == null) {
                return null;
            }
            return intent.getData();
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.PictureSelectorSystemFragment$丨il, reason: invalid class name and case insensitive filesystem */
    public class C2527il extends ActivityResultContract {
        public C2527il() {
        }

        @Override // androidx.activity.result.contract.ActivityResultContract
        public Intent createIntent(Context context, String str) {
            return TextUtils.equals("video/*", str) ? new Intent("android.intent.action.PICK", MediaStore.Video.Media.EXTERNAL_CONTENT_URI) : TextUtils.equals("audio/*", str) ? new Intent("android.intent.action.PICK", MediaStore.Audio.Media.EXTERNAL_CONTENT_URI) : new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        }

        @Override // androidx.activity.result.contract.ActivityResultContract
        public Uri parseResult(int i, Intent intent) {
            if (intent == null) {
                return null;
            }
            return intent.getData();
        }
    }

    @Override // com.luck.picture.lib.basic.PictureCommonFragment
    /* JADX INFO: renamed from: il丨l丨 */
    public void mo6981ill(String[] strArr) {
        m7181iILilI(false, null);
        this.f7920LlIl.getClass();
        if (ILiL.IL1Iii.m336iILLL1(this.f7920LlIl.f21862IL1Iii, getContext())) {
            m7102IL1iLI();
        } else {
            iIi1.I1I(getContext(), getString(R$string.ps_jurisdiction));
            mo7074LlLiLL();
        }
        ILiL.ILil.f21369IL1Iii = new String[0];
    }

    /* JADX INFO: renamed from: 丨IL1i丨LI, reason: contains not printable characters */
    public final void m7102IL1iLI() {
        m7181iILilI(false, null);
        p026I1L.lLi1LL lli1ll = this.f7920LlIl;
        if (lli1ll.f697il == 1) {
            if (lli1ll.f21862IL1Iii == p026I1L.IL.IL1Iii()) {
                this.f27567iIilII1.launch("image/*,video/*");
                return;
            } else {
                this.f7822ili11.launch(m7100I11IIi());
                return;
            }
        }
        if (lli1ll.f21862IL1Iii == p026I1L.IL.IL1Iii()) {
            this.f7823li11.launch("image/*,video/*");
        } else {
            this.f27566i1.launch(m7100I11IIi());
        }
    }

    /* JADX INFO: renamed from: LL丨, reason: contains not printable characters */
    public static PictureSelectorSystemFragment m7091LL() {
        return new PictureSelectorSystemFragment();
    }

    /* JADX INFO: renamed from: I11II丨i, reason: contains not printable characters */
    public final String m7100I11IIi() {
        return this.f7920LlIl.f21862IL1Iii == p026I1L.IL.m1102IL() ? "video/*" : this.f7920LlIl.f21862IL1Iii == p026I1L.IL.ILil() ? "audio/*" : "image/*";
    }

    /* JADX INFO: renamed from: IL11L丨, reason: contains not printable characters */
    public final void m7101IL11L() {
        this.f27566i1 = registerForActivityResult(new IiL(), new L11I());
    }

    public final void L1ii1() {
        this.f7823li11 = registerForActivityResult(new I1I(), new IL());
    }

    public final void L1li1() {
        this.f7822ili11 = registerForActivityResult(new C2527il(), new IL1Iii());
    }

    public final void Li1l() {
        this.f27567iIilII1 = registerForActivityResult(new lLi1LL(), new iILLL1());
    }

    @Override // com.luck.picture.lib.basic.PictureCommonFragment
    /* JADX INFO: renamed from: 丨iI丨丨LLl */
    public int mo6983iILLl() {
        return R$layout.ps_empty;
    }

    /* JADX INFO: renamed from: 丨ll丨I11I, reason: contains not printable characters */
    public final void m7103llI11I() {
        p026I1L.lLi1LL lli1ll = this.f7920LlIl;
        if (lli1ll.f697il == 1) {
            if (lli1ll.f21862IL1Iii == p026I1L.IL.IL1Iii()) {
                Li1l();
                return;
            } else {
                L1li1();
                return;
            }
        }
        if (lli1ll.f21862IL1Iii == p026I1L.IL.IL1Iii()) {
            L1ii1();
        } else {
            m7101IL11L();
        }
    }

    @Override // com.luck.picture.lib.basic.PictureCommonFragment, androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == 0) {
            mo7074LlLiLL();
        }
    }

    @Override // com.luck.picture.lib.basic.PictureCommonFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        ActivityResultLauncher activityResultLauncher = this.f7823li11;
        if (activityResultLauncher != null) {
            activityResultLauncher.unregister();
        }
        ActivityResultLauncher activityResultLauncher2 = this.f27567iIilII1;
        if (activityResultLauncher2 != null) {
            activityResultLauncher2.unregister();
        }
        ActivityResultLauncher activityResultLauncher3 = this.f27566i1;
        if (activityResultLauncher3 != null) {
            activityResultLauncher3.unregister();
        }
        ActivityResultLauncher activityResultLauncher4 = this.f7822ili11;
        if (activityResultLauncher4 != null) {
            activityResultLauncher4.unregister();
        }
    }

    @Override // com.luck.picture.lib.basic.PictureCommonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        m7103llI11I();
        if (ILiL.IL1Iii.m336iILLL1(this.f7920LlIl.f21862IL1Iii, getContext())) {
            m7102IL1iLI();
            return;
        }
        String[] strArrIL1Iii = ILiL.ILil.IL1Iii(llI(), this.f7920LlIl.f21862IL1Iii);
        m7181iILilI(true, strArrIL1Iii);
        this.f7920LlIl.getClass();
        ILiL.IL1Iii.ILil().m340lIiI(this, strArrIL1Iii, new ILil(strArrIL1Iii));
    }
}
