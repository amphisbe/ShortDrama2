package com.airbnb.lottie;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import okio.BufferedSource;
import okio.Okio;
import p070Ll1.iILLL1;

/* JADX INFO: renamed from: com.airbnb.lottie.ll丨L1ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class llL1ii {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final Map f24607IL1Iii = new HashMap();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final byte[] f24608ILil = {80, 75, 3, 4};

    public static iILLl Lil(InputStream inputStream, String str) {
        return LlLI1(inputStream, str, true);
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static iILLl m3674llL1ii(JsonReader jsonReader, String str) {
        return m3673lIlii(jsonReader, str, true);
    }

    public static LIll I11L(Context context, String str) {
        return llliI(context, str, "url_" + str);
    }

    public static /* synthetic */ void I1I(String str, AtomicBoolean atomicBoolean, Throwable th) {
        f24607IL1Iii.remove(str);
        atomicBoolean.set(true);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static LIll m3664ILl(final InputStream inputStream, final String str) {
        return m3666IiL(str, new Callable() { // from class: com.airbnb.lottie.ILL
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return llL1ii.Lil(inputStream, str);
            }
        });
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static LIll m3666IiL(final String str, Callable callable) {
        final L11I l11iIL1Iii = str == null ? null : iILLL1.ILil().IL1Iii(str);
        if (l11iIL1Iii != null) {
            return new LIll(new Callable() { // from class: com.airbnb.lottie.lIi丨I
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return llL1ii.m3670iILLL1(l11iIL1Iii);
                }
            });
        }
        if (str != null) {
            Map map = f24607IL1Iii;
            if (map.containsKey(str)) {
                return (LIll) map.get(str);
            }
        }
        LIll lIll = new LIll(callable);
        if (str != null) {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            lIll.m3634IL(new llI() { // from class: com.airbnb.lottie.IL丨丨l
                @Override // com.airbnb.lottie.llI
                public final void onResult(Object obj) {
                    llL1ii.m3675lLi1LL(str, atomicBoolean, (L11I) obj);
                }
            });
            lIll.I1I(new llI() { // from class: com.airbnb.lottie.Lil
                @Override // com.airbnb.lottie.llI
                public final void onResult(Object obj) {
                    llL1ii.I1I(str, atomicBoolean, (Throwable) obj);
                }
            });
            if (!atomicBoolean.get()) {
                f24607IL1Iii.put(str, lIll);
            }
        }
        return lIll;
    }

    public static String LL1IL(Context context, int i) {
        StringBuilder sb = new StringBuilder();
        sb.append("rawRes");
        sb.append(m3669LlLLL(context) ? "_night_" : "_day_");
        sb.append(i);
        return sb.toString();
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static iILLl m3667Ll1(Context context, String str) {
        return m3671lIiI(context, str, "asset_" + str);
    }

    public static LIll iIlLiL(Context context, final int i, final String str) {
        final WeakReference weakReference = new WeakReference(context);
        final Context applicationContext = context.getApplicationContext();
        return m3666IiL(str, new Callable() { // from class: com.airbnb.lottie.LlLI1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return llL1ii.IL1Iii(weakReference, applicationContext, i, str);
            }
        });
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static /* synthetic */ iILLl m3670iILLL1(L11I l11i) {
        return new iILLl(l11i);
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static iILLl m3671lIiI(Context context, String str, String str2) {
        try {
            if (!str.endsWith(".zip") && !str.endsWith(".lottie")) {
                return Lil(context.getAssets().open(str), str2);
            }
            return m3678l(new ZipInputStream(context.getAssets().open(str)), str2);
        } catch (IOException e) {
            return new iILLl((Throwable) e);
        }
    }

    public static LIll llliI(final Context context, final String str, final String str2) {
        return m3666IiL(str2, new Callable() { // from class: com.airbnb.lottie.丨il
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return llL1ii.ILil(context, str, str2);
            }
        });
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static /* synthetic */ void m3675lLi1LL(String str, AtomicBoolean atomicBoolean, L11I l11i) {
        f24607IL1Iii.remove(str);
        atomicBoolean.set(true);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static LIll m3676il(Context context, String str) {
        return ILL(context, str, "asset_" + str);
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public static iILLl m36791(ZipInputStream zipInputStream, String str) {
        HashMap map = new HashMap();
        try {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            L11I l11i = null;
            while (nextEntry != null) {
                String name = nextEntry.getName();
                if (name.contains("__MACOSX")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().equalsIgnoreCase("manifest.json")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().contains(".json")) {
                    l11i = (L11I) m3673lIlii(JsonReader.LlLI1(Okio.buffer(Okio.source(zipInputStream))), null, false).ILil();
                } else if (name.contains(".png") || name.contains(".webp") || name.contains(BrandSafetyUtils.a) || name.contains(".jpeg")) {
                    map.put(name.split("/")[r1.length - 1], BitmapFactory.decodeStream(zipInputStream));
                } else {
                    zipInputStream.closeEntry();
                }
                nextEntry = zipInputStream.getNextEntry();
            }
            if (l11i == null) {
                return new iILLl((Throwable) new IllegalArgumentException("Unable to parse composition"));
            }
            for (Map.Entry entry : map.entrySet()) {
                C0135 c0135M3668L11I = m3668L11I(l11i, (String) entry.getKey());
                if (c0135M3668L11I != null) {
                    c0135M3668L11I.m3764lLi1LL(iIi1.ILL.m10115Ll1((Bitmap) entry.getValue(), c0135M3668L11I.Ilil(), c0135M3668L11I.I1I()));
                }
            }
            for (Map.Entry entry2 : l11i.m3661il().entrySet()) {
                if (((C0135) entry2.getValue()).IL1Iii() == null) {
                    return new iILLl((Throwable) new IllegalStateException("There is no image for " + ((C0135) entry2.getValue()).ILil()));
                }
            }
            if (str != null) {
                iILLL1.ILil().I1I(str, l11i);
            }
            return new iILLl(l11i);
        } catch (IOException e) {
            return new iILLl((Throwable) e);
        }
    }

    public static iILLl I11li1(Context context, int i) {
        return m3677lL(context, i, LL1IL(context, i));
    }

    public static /* synthetic */ iILLl IL1Iii(WeakReference weakReference, Context context, int i, String str) {
        Context context2 = (Context) weakReference.get();
        if (context2 != null) {
            context = context2;
        }
        return m3677lL(context, i, str);
    }

    public static LIll ILL(Context context, final String str, final String str2) {
        final Context applicationContext = context.getApplicationContext();
        return m3666IiL(str2, new Callable() { // from class: com.airbnb.lottie.Ll丨1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return llL1ii.m3671lIiI(applicationContext, str, str2);
            }
        });
    }

    public static /* synthetic */ iILLl ILil(Context context, String str, String str2) {
        iILLl iilllI1I = I1I.m3633IL(context).I1I(str, str2);
        if (str2 != null && iilllI1I.ILil() != null) {
            iILLL1.ILil().I1I(str2, (L11I) iilllI1I.ILil());
        }
        return iilllI1I;
    }

    public static iILLl LlLI1(InputStream inputStream, String str, boolean z) {
        try {
            return m3674llL1ii(JsonReader.LlLI1(Okio.buffer(Okio.source(inputStream))), str);
        } finally {
            if (z) {
                iIi1.ILL.I1I(inputStream);
            }
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static C0135 m3668L11I(L11I l11i, String str) {
        for (C0135 c0135 : l11i.m3661il().values()) {
            if (c0135.ILil().equals(str)) {
                return c0135;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public static boolean m3669LlLLL(Context context) {
        if ((context.getResources().getConfiguration().uiMode & 48) == 32) {
            return true;
        }
        return false;
    }

    public static LIll iIi1(Context context, int i) {
        return iIlLiL(context, i, LL1IL(context, i));
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public static Boolean m3672lIII(BufferedSource bufferedSource) {
        try {
            BufferedSource bufferedSourcePeek = bufferedSource.peek();
            for (byte b : f24608ILil) {
                if (bufferedSourcePeek.readByte() != b) {
                    return Boolean.FALSE;
                }
            }
            bufferedSourcePeek.close();
            return Boolean.TRUE;
        } catch (Exception e) {
            iIi1.iILLL1.ILil("Failed to check zip file header", e);
            return Boolean.FALSE;
        } catch (NoSuchMethodError unused) {
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static iILLl m3673lIlii(JsonReader jsonReader, String str, boolean z) {
        try {
            try {
                L11I l11iIL1Iii = p173llL1ii.llliI.IL1Iii(jsonReader);
                if (str != null) {
                    iILLL1.ILil().I1I(str, l11iIL1Iii);
                }
                iILLl iilll = new iILLl(l11iIL1Iii);
                if (z) {
                    iIi1.ILL.I1I(jsonReader);
                }
                return iilll;
            } catch (Exception e) {
                iILLl iilll2 = new iILLl((Throwable) e);
                if (z) {
                    iIi1.ILL.I1I(jsonReader);
                }
                return iilll2;
            }
        } catch (Throwable th) {
            if (z) {
                iIi1.ILL.I1I(jsonReader);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public static iILLl m3677lL(Context context, int i, String str) {
        try {
            BufferedSource bufferedSourceBuffer = Okio.buffer(Okio.source(context.getResources().openRawResource(i)));
            if (m3672lIII(bufferedSourceBuffer).booleanValue()) {
                return m3678l(new ZipInputStream(bufferedSourceBuffer.inputStream()), str);
            }
            return Lil(bufferedSourceBuffer.inputStream(), str);
        } catch (Resources.NotFoundException e) {
            return new iILLl((Throwable) e);
        }
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public static iILLl m3678l(ZipInputStream zipInputStream, String str) {
        try {
            return m36791(zipInputStream, str);
        } finally {
            iIi1.ILL.I1I(zipInputStream);
        }
    }
}
