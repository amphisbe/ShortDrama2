package com.novelah.util.splashAD;

import LlIILI.IL1Iii;
import android.app.Activity;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.example.mvvm.utils.MainConstant;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.enums.PopupAnimation;
import com.novelah.App;
import com.novelah.net.J2KCallBackWithT;
import com.novelah.net.JavaToKotlinNet;
import com.novelah.net.request.OpenScreenShowTimeRequest;
import com.novelah.net.response.OpenScreenAdvResponse;
import com.novelah.util.LlLI1;
import com.ruite.ad.utils.SPUtils;
import iIilII1.ILL;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import p131iI1II.IL;

/* JADX INFO: renamed from: com.novelah.util.splashAD.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class iILLL1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public Activity f28908IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public com.novelah.util.splashAD.I1I f28909ILil;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public LlLI1 f13112lLi1LL;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public boolean f28907I1I = false;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int f13111IL = 3000;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public boolean f28910Ilil = false;

    /* JADX INFO: renamed from: com.novelah.util.splashAD.iI丨LLL1$I1I */
    public class I1I implements p184li11.I1I {
        @Override // p184li11.I1I
        public boolean ILil(GlideException glideException, Object obj, ILL ill, boolean z) {
            return false;
        }

        public I1I() {
        }

        @Override // p184li11.I1I
        /* JADX INFO: renamed from: I1I, reason: merged with bridge method [inline-methods] */
        public boolean IL1Iii(File file, Object obj, ILL ill, DataSource dataSource, boolean z) {
            if (iILLL1.this.m8565L11I(file.getAbsolutePath(), App.instance.getCacheDir().getAbsolutePath() + "/splash_cache.png") && !iILLL1.this.f28907I1I && !iILLL1.this.f28910Ilil) {
                SplashAdDialog splashAdDialog = new SplashAdDialog(iILLL1.this.f28908IL1Iii, iILLL1.this.f28909ILil);
                iILLL1.this.f28909ILil.setSplashAdDialog(splashAdDialog);
                new IL1Iii.C0067IL1Iii(iILLL1.this.f28908IL1Iii).m2545lLi1LL(false).LlLI1(PopupAnimation.TranslateAlphaFromRight).m2537IL(Boolean.FALSE).ILil(splashAdDialog).show();
                LlLI1 llLI1 = iILLL1.this.f13112lLi1LL;
                if (llLI1 != null) {
                    llLI1.cancel();
                }
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: com.novelah.util.splashAD.iI丨LLL1$IL1Iii */
    public class IL1Iii extends LlLI1 {
        @Override // com.novelah.util.LlLI1
        public void onTick(long j) {
        }

        public IL1Iii(long j, long j2) {
            super(j, j2);
        }

        @Override // com.novelah.util.LlLI1
        public void onFinish() {
            iILLL1.this.f13112lLi1LL.cancel();
            iILLL1.this.f28907I1I = true;
            if (iILLL1.this.f28909ILil != null) {
                iILLL1.this.f28909ILil.splashAdClose();
            }
        }
    }

    /* JADX INFO: renamed from: com.novelah.util.splashAD.iI丨LLL1$ILil */
    public class ILil extends IL {
        public ILil() {
        }

        public final /* synthetic */ void ILil(OpenScreenAdvResponse openScreenAdvResponse) {
            if (openScreenAdvResponse == null) {
                return;
            }
            try {
                SPUtils.putString(MainConstant.Splash_AD_Last_Json, new com.google.gson.I1I().I11li1(openScreenAdvResponse));
                iILLL1.this.ILL(openScreenAdvResponse.getPopcontent());
            } catch (Exception unused) {
            }
        }

        @Override // p131iI1II.IL, p131iI1II.lLi1LL
        public void onDismiss(BasePopupView basePopupView) {
            super.onDismiss(basePopupView);
            JavaToKotlinNet.INSTANCE.openScreenShowTime(new OpenScreenShowTimeRequest(), new J2KCallBackWithT() { // from class: com.novelah.util.splashAD.I丨iL
                @Override // com.novelah.net.J2KCallBackWithT
                public final void backT(Object obj) {
                    this.f28904IL1Iii.ILil((OpenScreenAdvResponse) obj);
                }
            });
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final boolean m8565L11I(String str, String str2) {
        try {
            File file = new File(str);
            File file2 = new File(str2);
            if (file2.exists()) {
                file2.delete();
            }
            if (file.exists()) {
                FileInputStream fileInputStream = new FileInputStream(str);
                FileOutputStream fileOutputStream = new FileOutputStream(str2);
                byte[] bArr = new byte[1444];
                while (true) {
                    int i = fileInputStream.read(bArr);
                    if (i == -1) {
                        break;
                    }
                    fileOutputStream.write(bArr, 0, i);
                }
                fileInputStream.close();
            }
            SPUtils.putString(MainConstant.Splash_AD_Cache_Img_Path, str2);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public final void ILL(String str) {
        com.bumptech.glide.ILil.I11li1(App.instance).m4208iILLL1().m4202l1L(str).IL1(new I1I()).m4196IiIi();
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public void m8564Ll1() {
        com.novelah.util.splashAD.I1I i1i = this.f28909ILil;
        if (i1i == null || this.f28908IL1Iii == null) {
            return;
        }
        if (!i1i.beforeShow()) {
            this.f28909ILil.splashAdClose();
            return;
        }
        if (!SPUtils.getString(MainConstant.Splash_AD_Cache_Img_Path, "").isEmpty() && !SPUtils.getString(MainConstant.Splash_AD_Last_Json, "").isEmpty()) {
            this.f28910Ilil = true;
            SplashAdDialog splashAdDialog = new SplashAdDialog(this.f28908IL1Iii, this.f28909ILil);
            this.f28909ILil.setSplashAdDialog(splashAdDialog);
            new IL1Iii.C0067IL1Iii(this.f28908IL1Iii).m2545lLi1LL(false).LlLI1(PopupAnimation.TranslateAlphaFromRight).iIi1(new ILil()).m2537IL(Boolean.FALSE).ILil(splashAdDialog).show();
            return;
        }
        IL1Iii iL1Iii = new IL1Iii(this.f13111IL, 1000L);
        this.f13112lLi1LL = iL1Iii;
        iL1Iii.start();
        JavaToKotlinNet.INSTANCE.openScreenShowTime(new OpenScreenShowTimeRequest(), new J2KCallBackWithT() { // from class: com.novelah.util.splashAD.l丨Li1LL
            @Override // com.novelah.net.J2KCallBackWithT
            public final void backT(Object obj) {
                this.f28913IL1Iii.m8566il((OpenScreenAdvResponse) obj);
            }
        });
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final /* synthetic */ void m8566il(OpenScreenAdvResponse openScreenAdvResponse) {
        if (openScreenAdvResponse == null) {
            return;
        }
        if (openScreenAdvResponse.getPopid() == null) {
            LlLI1 llLI1 = this.f13112lLi1LL;
            if (llLI1 != null) {
                llLI1.onFinish();
                return;
            }
            return;
        }
        try {
            SPUtils.putString(MainConstant.Splash_AD_Last_Json, new com.google.gson.I1I().I11li1(openScreenAdvResponse));
            ILL(openScreenAdvResponse.getPopcontent());
        } catch (Exception unused) {
            LlLI1 llLI12 = this.f13112lLi1LL;
            if (llLI12 != null) {
                llLI12.onFinish();
            }
        }
    }

    public iILLL1(Activity activity, com.novelah.util.splashAD.I1I i1i) {
        this.f28908IL1Iii = activity;
        this.f28909ILil = i1i;
    }
}
