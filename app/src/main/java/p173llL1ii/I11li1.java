package p173llL1ii;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.collection.SparseArrayCompat;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.airbnb.lottie.L11I;
import com.airbnb.lottie.parser.moshi.JsonReader;
import iIi1.AbstractC3359il;
import iIi1.ILL;
import iIlLiL.IL1Iii;
import java.io.IOException;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class I11li1 {

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static SparseArrayCompat f31680ILil;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final Interpolator f31679IL1Iii = new LinearInterpolator();

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static JsonReader.IL1Iii f31678I1I = JsonReader.IL1Iii.IL1Iii("t", CmcdData.STREAMING_FORMAT_SS, "e", "o", "i", "h", "to", "ti");

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static JsonReader.IL1Iii f17518IL = JsonReader.IL1Iii.IL1Iii("x", "y");

    public static IL1Iii I1I(JsonReader jsonReader, L11I l11i, float f, L11 l112, boolean z, boolean z2) {
        return (z && z2) ? Ilil(l11i, jsonReader, f, l112) : z ? m13670IL(l11i, jsonReader, f, l112) : m13673lLi1LL(jsonReader, f, l112);
    }

    public static WeakReference IL1Iii(int i) {
        WeakReference weakReference;
        synchronized (I11li1.class) {
            weakReference = (WeakReference) m13672iILLL1().get(i);
        }
        return weakReference;
    }

    public static Interpolator ILil(PointF pointF, PointF pointF2) {
        Interpolator interpolatorCreate;
        pointF.x = AbstractC3359il.ILil(pointF.x, -1.0f, 1.0f);
        pointF.y = AbstractC3359il.ILil(pointF.y, -100.0f, 100.0f);
        pointF2.x = AbstractC3359il.ILil(pointF2.x, -1.0f, 1.0f);
        float fILil = AbstractC3359il.ILil(pointF2.y, -100.0f, 100.0f);
        pointF2.y = fILil;
        int iM10116L11I = ILL.m10116L11I(pointF.x, pointF.y, pointF2.x, fILil);
        WeakReference weakReferenceIL1Iii = IL1Iii(iM10116L11I);
        Interpolator interpolator = weakReferenceIL1Iii != null ? (Interpolator) weakReferenceIL1Iii.get() : null;
        if (weakReferenceIL1Iii != null && interpolator != null) {
            return interpolator;
        }
        try {
            interpolatorCreate = PathInterpolatorCompat.create(pointF.x, pointF.y, pointF2.x, pointF2.y);
        } catch (IllegalArgumentException e) {
            interpolatorCreate = "The Path cannot loop back on itself.".equals(e.getMessage()) ? PathInterpolatorCompat.create(Math.min(pointF.x, 1.0f), pointF.y, Math.max(pointF2.x, 0.0f), pointF2.y) : new LinearInterpolator();
        }
        try {
            m13671IiL(iM10116L11I, new WeakReference(interpolatorCreate));
        } catch (ArrayIndexOutOfBoundsException unused) {
        }
        return interpolatorCreate;
    }

    /* JADX WARN: Removed duplicated region for block: B:93:0x01e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static iIlLiL.IL1Iii Ilil(com.airbnb.lottie.L11I r21, com.airbnb.lottie.parser.moshi.JsonReader r22, float r23, p173llL1ii.L11 r24) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 520
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p173llL1ii.I11li1.Ilil(com.airbnb.lottie.L丨1丨1丨I, com.airbnb.lottie.parser.moshi.JsonReader, float, ll丨L1ii.L11丨):iIlLiL.IL1Iii");
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static void m13671IiL(int i, WeakReference weakReference) {
        synchronized (I11li1.class) {
            f31680ILil.put(i, weakReference);
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static SparseArrayCompat m13672iILLL1() {
        if (f31680ILil == null) {
            f31680ILil = new SparseArrayCompat();
        }
        return f31680ILil;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static IL1Iii m13670IL(L11I l11i, JsonReader jsonReader, float f, L11 l112) throws IOException {
        Interpolator interpolatorILil;
        Interpolator interpolator;
        Object obj;
        jsonReader.mo3744IL();
        PointF pointFIlil = null;
        Object objIL1Iii = null;
        Object objIL1Iii2 = null;
        PointF pointFIlil2 = null;
        PointF pointFIlil3 = null;
        float fILL = 0.0f;
        boolean z = false;
        PointF pointFIlil4 = null;
        while (jsonReader.mo3752iILLL1()) {
            switch (jsonReader.iIlLiL(f31678I1I)) {
                case 0:
                    fILL = (float) jsonReader.ILL();
                    break;
                case 1:
                    objIL1Iii2 = l112.IL1Iii(jsonReader, f);
                    break;
                case 2:
                    objIL1Iii = l112.IL1Iii(jsonReader, f);
                    break;
                case 3:
                    pointFIlil = iIlLiL.Ilil(jsonReader, 1.0f);
                    break;
                case 4:
                    pointFIlil4 = iIlLiL.Ilil(jsonReader, 1.0f);
                    break;
                case 5:
                    if (jsonReader.mo3750Ll1() == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    break;
                case 6:
                    pointFIlil2 = iIlLiL.Ilil(jsonReader, f);
                    break;
                case 7:
                    pointFIlil3 = iIlLiL.Ilil(jsonReader, f);
                    break;
                default:
                    jsonReader.mo3757l();
                    break;
            }
        }
        jsonReader.mo3756lLi1LL();
        if (z) {
            interpolator = f31679IL1Iii;
            obj = objIL1Iii2;
        } else {
            if (pointFIlil != null && pointFIlil4 != null) {
                interpolatorILil = ILil(pointFIlil, pointFIlil4);
            } else {
                interpolatorILil = f31679IL1Iii;
            }
            interpolator = interpolatorILil;
            obj = objIL1Iii;
        }
        IL1Iii iL1Iii = new IL1Iii(l11i, objIL1Iii2, obj, interpolator, fILL, null);
        iL1Iii.f30012Lil = pointFIlil2;
        iL1Iii.f30013LlLI1 = pointFIlil3;
        return iL1Iii;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static IL1Iii m13673lLi1LL(JsonReader jsonReader, float f, L11 l112) {
        return new IL1Iii(l112.IL1Iii(jsonReader, f));
    }
}
