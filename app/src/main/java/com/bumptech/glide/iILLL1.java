package com.bumptech.glide;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import androidx.tracing.Trace;
import com.bumptech.glide.I1I;
import com.bumptech.glide.load.data.Ll1;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import java.io.File;
import java.io.InputStream;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;
import p005IIiI.IiL;
import p005IIiI.Ll1;
import p039L11.C0032;
import p039L11.ILL;
import p039L11.L11I;
import p039L11.LL1IL;
import p039L11.LlLLL;
import p039L11.l;
import p039L11.l1IIi1;
import p039L11.lL;
import p048LIl.lLi1LL;
import p049LIll.C1;
import p049LIll.I11L;
import p049LIll.I11li1;
import p049LIll.IL;
import p049LIll.IL1Iii;
import p049LIll.ILil;
import p049LIll.IiL;
import p049LIll.LlLI1;
import p049LIll.iIlLiL;
import p049LIll.l;
import p049LIll.lIiI;
import p049LIll.lLi1LL;
import p049LIll.llliI;
import p066LlIl.IL1Iii;
import p073L1l.IL;
import p124ill.I1I;
import p124ill.IL;
import p124ill.IL1Iii;
import p124ill.ILil;
import p124ill.IiL;

/* JADX INFO: renamed from: com.bumptech.glide.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class iILLL1 {

    /* JADX INFO: renamed from: com.bumptech.glide.iI丨LLL1$IL1Iii */
    public class IL1Iii implements lLi1LL.ILil {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ List f24877I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public boolean f24878IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ ILil f24879ILil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final /* synthetic */ p002I1L11L.IL1Iii f4518IL;

        public IL1Iii(ILil iLil, List list, p002I1L11L.IL1Iii iL1Iii) {
            this.f24879ILil = iLil;
            this.f24877I1I = list;
            this.f4518IL = iL1Iii;
        }

        @Override // p048LIl.lLi1LL.ILil
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public Registry get() {
            if (this.f24878IL1Iii) {
                throw new IllegalStateException("Recursive Registry initialization! In your AppGlideModule and LibraryGlideModules, Make sure you're using the provided Registry rather calling glide.getRegistry()!");
            }
            Trace.beginSection("Glide registry");
            this.f24878IL1Iii = true;
            try {
                return iILLL1.IL1Iii(this.f24879ILil, this.f24877I1I, this.f4518IL);
            } finally {
                this.f24878IL1Iii = false;
                Trace.endSection();
            }
        }
    }

    public static void ILil(Context context, Registry registry, IL il2, p073L1l.ILil iLil, lLi1LL lli1ll) {
        p266.iILLL1 l11i;
        p266.iILLL1 i1i;
        String str;
        Registry registry2;
        registry.Lil(new DefaultImageHeaderParser());
        int i = Build.VERSION.SDK_INT;
        if (i >= 27) {
            registry.Lil(new lL());
        }
        Resources resources = context.getResources();
        List listM4220iILLL1 = registry.m4220iILLL1();
        LLL.IL1Iii iL1Iii = new LLL.IL1Iii(context, listM4220iILLL1, il2, iLil);
        p266.iILLL1 iilll1M1292lIiI = l1IIi1.m1292lIiI(il2);
        com.bumptech.glide.load.resource.bitmap.IL1Iii iL1Iii2 = new com.bumptech.glide.load.resource.bitmap.IL1Iii(registry.m4220iILLL1(), resources.getDisplayMetrics(), il2, iLil);
        if (i < 28 || !lli1ll.IL1Iii(I1I.ILil.class)) {
            l11i = new L11I(iL1Iii2);
            i1i = new com.bumptech.glide.load.resource.bitmap.I1I(iL1Iii2, iLil);
        } else {
            i1i = new l();
            l11i = new ILL();
        }
        if (i >= 28) {
            registry.Ilil("Animation", InputStream.class, Drawable.class, IiL.m239lLi1LL(listM4220iILLL1, iLil));
            registry.Ilil("Animation", ByteBuffer.class, Drawable.class, IiL.IL1Iii(listM4220iILLL1, iLil));
        }
        Ll1 ll1 = new Ll1(context);
        p039L11.I1I i1i2 = new p039L11.I1I(iLil);
        p090iI1iI.IL1Iii iL1Iii3 = new p090iI1iI.IL1Iii();
        p090iI1iI.IL il3 = new p090iI1iI.IL();
        ContentResolver contentResolver = context.getContentResolver();
        registry.I1I(ByteBuffer.class, new p049LIll.I1I()).I1I(InputStream.class, new p049LIll.lL(iLil)).Ilil("Bitmap", ByteBuffer.class, Bitmap.class, l11i).Ilil("Bitmap", InputStream.class, Bitmap.class, i1i);
        if (ParcelFileDescriptorRewinder.I1I()) {
            str = "Animation";
            registry.Ilil("Bitmap", ParcelFileDescriptor.class, Bitmap.class, new LlLLL(iL1Iii2));
        } else {
            str = "Animation";
        }
        registry.Ilil("Bitmap", AssetFileDescriptor.class, Bitmap.class, l1IIi1.I1I(il2));
        String str2 = str;
        registry.Ilil("Bitmap", ParcelFileDescriptor.class, Bitmap.class, iilll1M1292lIiI).IL1Iii(Bitmap.class, Bitmap.class, llliI.IL1Iii.IL1Iii()).Ilil("Bitmap", Bitmap.class, Bitmap.class, new C0032()).m4216IL(Bitmap.class, i1i2).Ilil("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new p039L11.IL1Iii(resources, l11i)).Ilil("BitmapDrawable", InputStream.class, BitmapDrawable.class, new p039L11.IL1Iii(resources, i1i)).Ilil("BitmapDrawable", ParcelFileDescriptor.class, BitmapDrawable.class, new p039L11.IL1Iii(resources, iilll1M1292lIiI)).m4216IL(BitmapDrawable.class, new p039L11.ILil(il2, i1i2)).Ilil(str2, InputStream.class, GifDrawable.class, new LLL.L11I(listM4220iILLL1, iL1Iii, iLil)).Ilil(str2, ByteBuffer.class, GifDrawable.class, iL1Iii).m4216IL(GifDrawable.class, new LLL.I1I()).IL1Iii(p278LLlI1.IL1Iii.class, p278LLlI1.IL1Iii.class, llliI.IL1Iii.IL1Iii()).Ilil("Bitmap", p278LLlI1.IL1Iii.class, Bitmap.class, new LLL.iILLL1(il2)).ILil(Uri.class, Drawable.class, ll1).ILil(Uri.class, Bitmap.class, new LL1IL(ll1, il2)).LlLI1(new IL1Iii.C0068IL1Iii()).IL1Iii(File.class, ByteBuffer.class, new IL.ILil()).IL1Iii(File.class, InputStream.class, new IiL.lLi1LL()).ILil(File.class, File.class, new p182lliiI1.IL1Iii()).IL1Iii(File.class, ParcelFileDescriptor.class, new IiL.ILil()).IL1Iii(File.class, File.class, llliI.IL1Iii.IL1Iii()).LlLI1(new Ll1.IL1Iii(iLil));
        if (ParcelFileDescriptorRewinder.I1I()) {
            registry2 = registry;
            registry2.LlLI1(new ParcelFileDescriptorRewinder.IL1Iii());
        } else {
            registry2 = registry;
        }
        LlLI1 llLI1M2097iILLL1 = p049LIll.iILLL1.m2097iILLL1(context);
        LlLI1 llLI1I1I = p049LIll.iILLL1.I1I(context);
        LlLI1 llLI1Ilil = p049LIll.iILLL1.Ilil(context);
        Class cls = Integer.TYPE;
        registry2.IL1Iii(cls, InputStream.class, llLI1M2097iILLL1).IL1Iii(Integer.class, InputStream.class, llLI1M2097iILLL1).IL1Iii(cls, AssetFileDescriptor.class, llLI1I1I).IL1Iii(Integer.class, AssetFileDescriptor.class, llLI1I1I).IL1Iii(cls, Drawable.class, llLI1Ilil).IL1Iii(Integer.class, Drawable.class, llLI1Ilil).IL1Iii(Uri.class, InputStream.class, I11li1.m2077lLi1LL(context)).IL1Iii(Uri.class, AssetFileDescriptor.class, I11li1.Ilil(context));
        iIlLiL.I1I i1i3 = new iIlLiL.I1I(resources);
        iIlLiL.IL1Iii iL1Iii4 = new iIlLiL.IL1Iii(resources);
        iIlLiL.ILil iLil2 = new iIlLiL.ILil(resources);
        registry2.IL1Iii(Integer.class, Uri.class, i1i3).IL1Iii(cls, Uri.class, i1i3).IL1Iii(Integer.class, AssetFileDescriptor.class, iL1Iii4).IL1Iii(cls, AssetFileDescriptor.class, iL1Iii4).IL1Iii(Integer.class, InputStream.class, iLil2).IL1Iii(cls, InputStream.class, iLil2);
        registry2.IL1Iii(String.class, InputStream.class, new lLi1LL.I1I()).IL1Iii(Uri.class, InputStream.class, new lLi1LL.I1I()).IL1Iii(String.class, InputStream.class, new I11L.I1I()).IL1Iii(String.class, ParcelFileDescriptor.class, new I11L.ILil()).IL1Iii(String.class, AssetFileDescriptor.class, new I11L.IL1Iii()).IL1Iii(Uri.class, InputStream.class, new IL1Iii.I1I(context.getAssets())).IL1Iii(Uri.class, AssetFileDescriptor.class, new IL1Iii.ILil(context.getAssets())).IL1Iii(Uri.class, InputStream.class, new ILil.IL1Iii(context)).IL1Iii(Uri.class, InputStream.class, new I1I.IL1Iii(context));
        if (i >= 29) {
            registry2.IL1Iii(Uri.class, InputStream.class, new IL.I1I(context));
            registry2.IL1Iii(Uri.class, ParcelFileDescriptor.class, new IL.ILil(context));
        }
        registry2.IL1Iii(Uri.class, InputStream.class, new l.IL(contentResolver)).IL1Iii(Uri.class, ParcelFileDescriptor.class, new l.ILil(contentResolver)).IL1Iii(Uri.class, AssetFileDescriptor.class, new l.IL1Iii(contentResolver)).IL1Iii(Uri.class, InputStream.class, new C1.IL1Iii()).IL1Iii(URL.class, InputStream.class, new IiL.IL1Iii()).IL1Iii(Uri.class, File.class, new lIiI.IL1Iii(context)).IL1Iii(p049LIll.L11I.class, InputStream.class, new IL1Iii.C1064IL1Iii()).IL1Iii(byte[].class, ByteBuffer.class, new ILil.IL1Iii()).IL1Iii(byte[].class, InputStream.class, new ILil.IL()).IL1Iii(Uri.class, Uri.class, llliI.IL1Iii.IL1Iii()).IL1Iii(Drawable.class, Drawable.class, llliI.IL1Iii.IL1Iii()).ILil(Drawable.class, Drawable.class, new p005IIiI.lIiI()).m4223llL1ii(Bitmap.class, BitmapDrawable.class, new p090iI1iI.ILil(resources)).m4223llL1ii(Bitmap.class, byte[].class, iL1Iii3).m4223llL1ii(Drawable.class, byte[].class, new p090iI1iI.I1I(il2, iL1Iii3, il3)).m4223llL1ii(GifDrawable.class, byte[].class, il3);
        p266.iILLL1 iilll1M1288IL = l1IIi1.m1288IL(il2);
        registry2.ILil(ByteBuffer.class, Bitmap.class, iilll1M1288IL);
        registry2.ILil(ByteBuffer.class, BitmapDrawable.class, new p039L11.IL1Iii(resources, iilll1M1288IL));
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static lLi1LL.ILil m4226IL(ILil iLil, List list, p002I1L11L.IL1Iii iL1Iii) {
        return new IL1Iii(iLil, list, iL1Iii);
    }

    public static void I1I(Context context, ILil iLil, Registry registry, List list, p002I1L11L.IL1Iii iL1Iii) {
        Iterator it = list.iterator();
        if (!it.hasNext()) {
            if (iL1Iii != null) {
                iL1Iii.IL1Iii(context, iLil, registry);
                return;
            }
            return;
        }
        androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(it.next());
        throw null;
    }

    public static Registry IL1Iii(ILil iLil, List list, p002I1L11L.IL1Iii iL1Iii) {
        p073L1l.IL ilM4181lLi1LL = iLil.m4181lLi1LL();
        p073L1l.ILil Ilil2 = iLil.Ilil();
        Context applicationContext = iLil.m4178L11I().getApplicationContext();
        lLi1LL lli1llM4186iILLL1 = iLil.m4178L11I().m4186iILLL1();
        Registry registry = new Registry();
        ILil(applicationContext, registry, ilM4181lLi1LL, Ilil2, lli1llM4186iILLL1);
        I1I(applicationContext, iLil, registry, list, iL1Iii);
        return registry;
    }
}
