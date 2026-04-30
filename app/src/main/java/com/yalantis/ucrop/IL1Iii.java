package com.yalantis.ucrop;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import p128i1Ii11l.I1I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class IL1Iii {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public Intent f29347IL1Iii = new Intent();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public Bundle f29348ILil;

    /* JADX INFO: renamed from: com.yalantis.ucrop.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public static class C1021IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Bundle f29349IL1Iii = new Bundle();

        public void I1I(boolean z) {
            this.f29349IL1Iii.putBoolean("com.yalantis.ucrop.ForbidCropGifWebp", z);
        }

        public Bundle IL1Iii() {
            return this.f29349IL1Iii;
        }

        public void ILL(boolean z) {
            this.f29349IL1Iii.putBoolean("com.yalantis.ucrop.ShowCropFrame", z);
        }

        public void ILil(boolean z) {
            this.f29349IL1Iii.putBoolean("com.yalantis.ucrop.DragSmoothToCenter", z);
        }

        /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
        public void m9182ILl(int i) {
            this.f29349IL1Iii.putInt("com.yalantis.ucrop.ToolbarColor", i);
        }

        public void Ilil(boolean z) {
            this.f29349IL1Iii.putBoolean("com.yalantis.ucrop.CustomLoaderCropBitmap", z);
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public void m9183IL(boolean z) {
            this.f29349IL1Iii.putBoolean("com.yalantis.ucrop.ForbidSkipCrop", z);
        }

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public void m9184IiL(boolean z) {
            this.f29349IL1Iii.putBoolean("com.yalantis.ucrop.FreeStyleCrop", z);
        }

        public void Lil(int i) {
            this.f29349IL1Iii.putInt("com.yalantis.ucrop.UcropToolbarWidgetColor", i);
        }

        public void LlLI1(float f, float f2) {
            this.f29349IL1Iii.putFloat("com.yalantis.ucrop.AspectRatioX", f);
            this.f29349IL1Iii.putFloat("com.yalantis.ucrop.AspectRatioY", f2);
        }

        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
        public void m9185Ll1(boolean z) {
            this.f29349IL1Iii.putBoolean("com.yalantis.ucrop.ShowCropGrid", z);
        }

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public void m9186L11I(boolean z) {
            this.f29349IL1Iii.putBoolean("com.yalantis.ucrop.HideBottomControls", z);
        }

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public void m9187iILLL1(String str) {
            this.f29349IL1Iii.putString("com.yalantis.ucrop.CropOutputDir", str);
        }

        /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
        public void m9188lIiI(int i) {
            this.f29349IL1Iii.putInt("com.yalantis.ucrop.StatusBarColor", i);
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public void m9189lLi1LL(boolean z) {
            this.f29349IL1Iii.putBoolean("com.yalantis.ucrop.CircleDimmedLayer", z);
        }

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public void m9190il(float f) {
            this.f29349IL1Iii.putFloat("com.yalantis.ucrop.MaxScaleMultiplier", f);
        }
    }

    public IL1Iii(Uri uri, Uri uri2) {
        Bundle bundle = new Bundle();
        this.f29348ILil = bundle;
        bundle.putParcelable("com.yalantis.ucrop.InputUri", uri);
        this.f29348ILil.putParcelable("com.yalantis.ucrop.OutputUri", uri2);
    }

    public static void safedk_Fragment_startActivityForResult_6fd6bf7695baae8f1a141a4d4340bbe1(Fragment p0, Intent p1, int p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroidx/fragment/app/Fragment;->startActivityForResult(Landroid/content/Intent;I)V");
        if (p1 == null) {
            return;
        }
        p0.startActivityForResult(p1, p2);
    }

    public static Uri I1I(Intent intent) {
        return (Uri) intent.getParcelableExtra("com.yalantis.ucrop.OutputUri");
    }

    public static Throwable IL1Iii(Intent intent) {
        return (Throwable) intent.getSerializableExtra("com.yalantis.ucrop.Error");
    }

    public static int Ilil(Intent intent) {
        return intent.getIntExtra("com.yalantis.ucrop.ImageHeight", -1);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static float m9174IL(Intent intent) {
        return intent.getFloatExtra("com.yalantis.ucrop.CropAspectRatio", 0.0f);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static int m9175IiL(Intent intent) {
        return intent.getIntExtra("com.yalantis.ucrop.ImageWidth", -1);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static IL1Iii m9176L11I(Uri uri, Uri uri2) {
        return new IL1Iii(uri, uri2);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static int m9177iILLL1(Intent intent) {
        return intent.getIntExtra("com.yalantis.ucrop.OffsetY", 0);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static int m9178lLi1LL(Intent intent) {
        return intent.getIntExtra("com.yalantis.ucrop.OffsetX", 0);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static IL1Iii m9179il(Uri uri, Uri uri2, ArrayList arrayList) {
        if (arrayList == null || arrayList.size() <= 0) {
            throw new IllegalArgumentException("Missing required parameters, count cannot be less than 1");
        }
        return arrayList.size() == 1 ? new IL1Iii(uri, uri2) : new IL1Iii(uri, uri2, arrayList);
    }

    public void ILL(I1I i1i) {
        ArrayList<String> stringArrayList = this.f29348ILil.getStringArrayList("com.yalantis.ucrop.CropTotalDataSource");
        boolean z = this.f29348ILil.getBoolean("com.yalantis.ucrop.CustomLoaderCropBitmap", false);
        if (((stringArrayList != null && stringArrayList.size() > 1) || z) && i1i == null) {
            throw new NullPointerException("Missing ImageEngine,please implement UCrop.setImageEngine");
        }
        p128i1Ii11l.ILil.f30708IL1Iii = i1i;
    }

    public Intent ILil(Context context) {
        ArrayList<String> stringArrayList = this.f29348ILil.getStringArrayList("com.yalantis.ucrop.CropTotalDataSource");
        if (stringArrayList == null || stringArrayList.size() <= 1) {
            this.f29347IL1Iii.setClass(context, UCropActivity.class);
        } else {
            this.f29347IL1Iii.setClass(context, UCropMultipleActivity.class);
        }
        this.f29347IL1Iii.putExtras(this.f29348ILil);
        return this.f29347IL1Iii;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public IL1Iii m9181lIiI(C1021IL1Iii c1021IL1Iii) {
        this.f29348ILil.putAll(c1021IL1Iii.IL1Iii());
        return this;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public void m9180Ll1(Context context, Fragment fragment, int i) {
        safedk_Fragment_startActivityForResult_6fd6bf7695baae8f1a141a4d4340bbe1(fragment, ILil(context), i);
    }

    public IL1Iii(Uri uri, Uri uri2, ArrayList arrayList) {
        Bundle bundle = new Bundle();
        this.f29348ILil = bundle;
        bundle.putParcelable("com.yalantis.ucrop.InputUri", uri);
        this.f29348ILil.putParcelable("com.yalantis.ucrop.OutputUri", uri2);
        this.f29348ILil.putStringArrayList("com.yalantis.ucrop.CropTotalDataSource", arrayList);
    }
}
