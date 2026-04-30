package iIiII;

import LIIiL.IL;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import com.bumptech.glide.IiL;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.luck.picture.lib.entity.LocalMedia;
import com.novelah.storyon.R$color;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.yalantis.ucrop.IL1Iii;
import i1.lLi1LL;
import java.io.File;
import java.util.ArrayList;
import p128i1Ii11l.I1I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class ILil implements p136iiIiiL.ILil {

    public class IL1Iii implements p128i1Ii11l.I1I {

        /* JADX INFO: renamed from: iIiII.ILil$IL1Iii$IL1Iii, reason: collision with other inner class name */
        public class C1041IL1Iii extends iIilII1.I1I {

            /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
            public final /* synthetic */ I1I.IL1Iii f15225ill;

            @Override // iIilII1.ILL
            public void onLoadCleared(Drawable drawable) {
            }

            public C1041IL1Iii(I1I.IL1Iii iL1Iii) {
                this.f15225ill = iL1Iii;
            }

            @Override // iIilII1.I1I, iIilII1.ILL
            public void onLoadFailed(Drawable drawable) {
                I1I.IL1Iii iL1Iii = this.f15225ill;
                if (iL1Iii != null) {
                    iL1Iii.IL1Iii(null);
                }
            }

            @Override // iIilII1.ILL
            public void onResourceReady(Bitmap bitmap, lLi1LL lli1ll) {
                I1I.IL1Iii iL1Iii;
                if ((bitmap == null || !bitmap.isRecycled()) && (iL1Iii = this.f15225ill) != null) {
                    iL1Iii.IL1Iii(bitmap);
                }
            }
        }

        public IL1Iii() {
        }

        @Override // p128i1Ii11l.I1I
        public void IL1Iii(Context context, Uri uri, int i, int i2, I1I.IL1Iii iL1Iii) {
            if (!I1I.IL1Iii(context)) {
                return;
            }
            ((IiL) com.bumptech.glide.ILil.I11li1(context).ILil().m13981iI1LI(i, i2)).Ll1(uri).m4195IL1iLI(new C1041IL1Iii(iL1Iii));
        }

        @Override // p128i1Ii11l.I1I
        public void ILil(Context context, String str, ImageView imageView) {
            if (!I1I.IL1Iii(context)) {
                return;
            }
            ((IiL) com.bumptech.glide.ILil.I11li1(context).m4203ILl(str).m13981iI1LI(SubsamplingScaleImageView.ORIENTATION_180, SubsamplingScaleImageView.ORIENTATION_180)).m4194iLI(imageView);
        }
    }

    public static String I1I(Context context) {
        File externalFilesDir = context.getExternalFilesDir("");
        if (externalFilesDir == null) {
            externalFilesDir = context.getExternalCacheDir();
        }
        File file = new File(externalFilesDir.getAbsolutePath(), "Sandbox");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath() + File.separator;
    }

    public static IL1Iii.C1021IL1Iii ILil(Context context) {
        IL1Iii.C1021IL1Iii c1021IL1Iii = new IL1Iii.C1021IL1Iii();
        c1021IL1Iii.m9186L11I(true);
        c1021IL1Iii.m9184IiL(false);
        c1021IL1Iii.ILL(true);
        c1021IL1Iii.m9185Ll1(true);
        c1021IL1Iii.m9189lLi1LL(false);
        c1021IL1Iii.LlLI1(1.0f, 1.0f);
        c1021IL1Iii.m9187iILLL1(I1I(context));
        c1021IL1Iii.ILil(false);
        c1021IL1Iii.Ilil(true);
        c1021IL1Iii.m9183IL(false);
        c1021IL1Iii.I1I(true);
        c1021IL1Iii.m9190il(100.0f);
        c1021IL1Iii.m9188lIiI(ContextCompat.getColor(context, R$color.ps_color_grey));
        c1021IL1Iii.m9182ILl(ContextCompat.getColor(context, R$color.ps_color_grey));
        c1021IL1Iii.Lil(ContextCompat.getColor(context, R$color.ps_color_white));
        return c1021IL1Iii;
    }

    @Override // p136iiIiiL.ILil
    public void IL1Iii(Fragment fragment, LocalMedia localMedia, ArrayList arrayList, int i) {
        Uri uriFromFile;
        String strM7229iILLL1 = localMedia.m7229iILLL1();
        if (!p026I1L.I1I.I1I(strM7229iILLL1) && !p026I1L.I1I.m1092iILLL1(strM7229iILLL1)) {
            uriFromFile = Uri.fromFile(new File(strM7229iILLL1));
        } else {
            uriFromFile = Uri.parse(strM7229iILLL1);
        }
        Uri uriFromFile2 = Uri.fromFile(new File(I1I(fragment.getContext()), IL.I1I("CROP_") + BrandSafetyUtils.a));
        IL1Iii.C1021IL1Iii c1021IL1IiiILil = ILil(fragment.getContext());
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            arrayList2.add(((LocalMedia) arrayList.get(i2)).m7229iILLL1());
        }
        com.yalantis.ucrop.IL1Iii iL1IiiM9179il = com.yalantis.ucrop.IL1Iii.m9179il(uriFromFile, uriFromFile2, arrayList2);
        iL1IiiM9179il.m9181lIiI(c1021IL1IiiILil);
        iL1IiiM9179il.ILL(new IL1Iii());
        iL1IiiM9179il.m9180Ll1(fragment.getActivity(), fragment, i);
    }
}
