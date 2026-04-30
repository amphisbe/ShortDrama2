package Lil;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import androidx.collection.LongSparseArray;
import com.airbnb.lottie.C1750LLlI1;
import com.airbnb.lottie.L11I;
import com.airbnb.lottie.L1l;
import com.airbnb.lottie.model.DocumentData;
import com.airbnb.lottie.model.layer.Layer;
import iIi1.ILL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.commons.io.IOUtils;
import p014ILl.Ll1;
import p075L11I.IL;
import p152lIiI.iILLL1;
import p152lIiI.lLi1LL;
import p247il.LlLI1;
import p247il.lIlii;

/* JADX INFO: renamed from: Lil.丨丨LLlI1, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class C1285LLlI1 extends com.airbnb.lottie.model.layer.IL1Iii {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public p247il.IL1Iii f1895I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public p247il.IL1Iii f1896IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public p247il.IL1Iii f1897ILLIi;

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public final LlLI1 f1898IIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public p247il.IL1Iii f1899L11;

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final StringBuilder f1900L111;

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public final C1750LLlI1 f1901LIll;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public p247il.IL1Iii f23039LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public p247il.IL1Iii f1902LlIl;

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public final Map f1903L1l;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public p247il.IL1Iii f1904iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final L11I f1905ill;

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public final Paint f1906l1IIi1;

    /* JADX INFO: renamed from: llI, reason: collision with root package name */
    public final Paint f23040llI;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public p247il.IL1Iii f1907lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public p247il.IL1Iii f1908li11;

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public final LongSparseArray f1909iILLl;

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public final Matrix f1910;

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public final RectF f1911LLlI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public p247il.IL1Iii f1912;

    /* JADX INFO: renamed from: Lil.丨丨LLlI1$IL1Iii */
    public class IL1Iii extends Paint {
        public IL1Iii(int i) {
            super(i);
            setStyle(Paint.Style.FILL);
        }
    }

    /* JADX INFO: renamed from: Lil.丨丨LLlI1$ILil */
    public class ILil extends Paint {
        public ILil(int i) {
            super(i);
            setStyle(Paint.Style.STROKE);
        }
    }

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final void m2382I1L11L(String str, DocumentData documentData, Matrix matrix, p070Ll1.ILil iLil, Canvas canvas, float f, float f2) {
        DocumentData documentData2;
        Matrix matrix2;
        Canvas canvas2;
        float f3;
        float fFloatValue;
        int i = 0;
        while (i < str.length()) {
            p070Ll1.I1I i1i = (p070Ll1.I1I) this.f1905ill.I1I().get(p070Ll1.I1I.I1I(str.charAt(i), iLil.IL1Iii(), iLil.I1I()));
            if (i1i == null) {
                documentData2 = documentData;
                matrix2 = matrix;
                canvas2 = canvas;
                f3 = f2;
            } else {
                documentData2 = documentData;
                matrix2 = matrix;
                canvas2 = canvas;
                f3 = f2;
                m2383IIiI(i1i, matrix2, f3, documentData2, canvas2);
                float fILil = ((float) i1i.ILil()) * f3 * ILL.Ilil() * f;
                float f4 = documentData2.f24613Ilil / 10.0f;
                p247il.IL1Iii iL1Iii = this.f1895I1L11L;
                if (iL1Iii != null) {
                    fFloatValue = ((Float) iL1Iii.mo16391IiL()).floatValue();
                } else {
                    p247il.IL1Iii iL1Iii2 = this.f1904iI1iI;
                    if (iL1Iii2 != null) {
                        fFloatValue = ((Float) iL1Iii2.mo16391IiL()).floatValue();
                    }
                    canvas2.translate(fILil + (f4 * f), 0.0f);
                }
                f4 += fFloatValue;
                canvas2.translate(fILil + (f4 * f), 0.0f);
            }
            i++;
            matrix = matrix2;
            f2 = f3;
            documentData = documentData2;
            canvas = canvas2;
        }
    }

    public final void LLL(String str, DocumentData documentData, Canvas canvas, float f) {
        int length = 0;
        while (length < str.length()) {
            String strM2385L11 = m2385L11(str, length);
            length += strM2385L11.length();
            m2390lliiI1(strM2385L11, documentData, canvas);
            canvas.translate(this.f23040llI.measureText(strM2385L11) + f, 0.0f);
        }
    }

    public final float i1(String str, p070Ll1.ILil iLil, float f, float f2) {
        float fILil = 0.0f;
        for (int i = 0; i < str.length(); i++) {
            p070Ll1.I1I i1i = (p070Ll1.I1I) this.f1905ill.I1I().get(p070Ll1.I1I.I1I(str.charAt(i), iLil.IL1Iii(), iLil.I1I()));
            if (i1i != null) {
                fILil = (float) (((double) fILil) + (i1i.ILil() * ((double) f) * ((double) ILL.Ilil()) * ((double) f2)));
            }
        }
        return fILil;
    }

    /* JADX INFO: renamed from: Lil.丨丨LLlI1$I1I */
    public static /* synthetic */ class I1I {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final /* synthetic */ int[] f23041IL1Iii;

        static {
            int[] iArr = new int[DocumentData.Justification.values().length];
            f23041IL1Iii = iArr;
            try {
                iArr[DocumentData.Justification.LEFT_ALIGN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f23041IL1Iii[DocumentData.Justification.RIGHT_ALIGN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f23041IL1Iii[DocumentData.Justification.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final void m2384ILLIi(DocumentData documentData, Matrix matrix, p070Ll1.ILil iLil, Canvas canvas) {
        Canvas canvas2 = canvas;
        p247il.IL1Iii iL1Iii = this.f1897ILLIi;
        float fFloatValue = (iL1Iii != null ? ((Float) iL1Iii.mo16391IiL()).floatValue() : documentData.f24609I1I) / 100.0f;
        float fM10117iILLL1 = ILL.m10117iILLL1(matrix);
        String str = documentData.f24610IL1Iii;
        float fIlil = documentData.f3631lLi1LL * ILL.Ilil();
        List listM2389ili11 = m2389ili11(str);
        int size = listM2389ili11.size();
        int i = 0;
        while (i < size) {
            String str2 = (String) listM2389ili11.get(i);
            float fI1 = i1(str2, iLil, fFloatValue, fM10117iILLL1);
            canvas2.save();
            m2392(documentData.f3627IL, canvas2, fI1);
            canvas2.translate(0.0f, (i * fIlil) - (((size - 1) * fIlil) / 2.0f));
            m2382I1L11L(str2, documentData, matrix, iLil, canvas2, fM10117iILLL1, fFloatValue);
            canvas.restore();
            i++;
            canvas2 = canvas;
        }
    }

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public final Typeface m2386LIl(p070Ll1.ILil iLil) {
        Typeface typeface;
        p247il.IL1Iii iL1Iii = this.f1908li11;
        if (iL1Iii != null && (typeface = (Typeface) iL1Iii.mo16391IiL()) != null) {
            return typeface;
        }
        Typeface typefaceM3776ILLIi = this.f1901LIll.m3776ILLIi(iLil.IL1Iii(), iLil.I1I());
        return typefaceM3776ILLIi != null ? typefaceM3776ILLIi : iLil.m2713IL();
    }

    public final List iIilII1(p070Ll1.I1I i1i) {
        if (this.f1903L1l.containsKey(i1i)) {
            return (List) this.f1903L1l.get(i1i);
        }
        List listIL1Iii = i1i.IL1Iii();
        int size = listIL1Iii.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList.add(new IL(this.f1901LIll, this, (Ll1) listIL1Iii.get(i)));
        }
        this.f1903L1l.put(i1i, arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final List m2389ili11(String str) {
        return Arrays.asList(str.replaceAll(IOUtils.LINE_SEPARATOR_WINDOWS, "\r").replaceAll(IOUtils.LINE_SEPARATOR_UNIX, "\r").split("\r"));
    }

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final void m2390lliiI1(String str, DocumentData documentData, Canvas canvas) {
        if (documentData.f24611ILL) {
            m2387LlIl(str, this.f23040llI, canvas);
            m2387LlIl(str, this.f1906l1IIi1, canvas);
        } else {
            m2387LlIl(str, this.f1906l1IIi1, canvas);
            m2387LlIl(str, this.f23040llI, canvas);
        }
    }

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final void m2392(DocumentData.Justification justification, Canvas canvas, float f) {
        int i = I1I.f23041IL1Iii[justification.ordinal()];
        if (i == 2) {
            canvas.translate(-f, 0.0f);
        } else {
            if (i != 3) {
                return;
            }
            canvas.translate((-f) / 2.0f, 0.0f);
        }
    }

    public C1285LLlI1(C1750LLlI1 c1750LLlI1, Layer layer) {
        iILLL1 iilll1;
        iILLL1 iilll12;
        lLi1LL lli1ll;
        lLi1LL lli1ll2;
        super(c1750LLlI1, layer);
        this.f1900L111 = new StringBuilder(2);
        this.f1911LLlI1 = new RectF();
        this.f1910 = new Matrix();
        this.f23040llI = new IL1Iii(1);
        this.f1906l1IIi1 = new ILil(1);
        this.f1903L1l = new HashMap();
        this.f1909iILLl = new LongSparseArray();
        this.f1901LIll = c1750LLlI1;
        this.f1905ill = layer.ILil();
        LlLI1 llLI1IL1Iii = layer.iIi1().IL1Iii();
        this.f1898IIi = llLI1IL1Iii;
        llLI1IL1Iii.IL1Iii(this);
        m3713L11I(llLI1IL1Iii);
        p152lIiI.LlLI1 llLI1IIlLiL = layer.iIlLiL();
        if (llLI1IIlLiL != null && (lli1ll2 = llLI1IIlLiL.f31082IL1Iii) != null) {
            p247il.IL1Iii IL1Iii2 = lli1ll2.IL1Iii();
            this.f1912 = IL1Iii2;
            IL1Iii2.IL1Iii(this);
            m3713L11I(this.f1912);
        }
        if (llLI1IIlLiL != null && (lli1ll = llLI1IIlLiL.f31083ILil) != null) {
            p247il.IL1Iii IL1Iii3 = lli1ll.IL1Iii();
            this.f1902LlIl = IL1Iii3;
            IL1Iii3.IL1Iii(this);
            m3713L11I(this.f1902LlIl);
        }
        if (llLI1IIlLiL != null && (iilll12 = llLI1IIlLiL.f31081I1I) != null) {
            p247il.IL1Iii IL1Iii4 = iilll12.IL1Iii();
            this.f1907lliiI1 = IL1Iii4;
            IL1Iii4.IL1Iii(this);
            m3713L11I(this.f1907lliiI1);
        }
        if (llLI1IIlLiL != null && (iilll1 = llLI1IIlLiL.f16920IL) != null) {
            p247il.IL1Iii IL1Iii5 = iilll1.IL1Iii();
            this.f1904iI1iI = IL1Iii5;
            IL1Iii5.IL1Iii(this);
            m3713L11I(this.f1904iI1iI);
        }
    }

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final void m2383IIiI(p070Ll1.I1I i1i, Matrix matrix, float f, DocumentData documentData, Canvas canvas) {
        List listIIilII1 = iIilII1(i1i);
        for (int i = 0; i < listIIilII1.size(); i++) {
            Path path = ((IL) listIIilII1.get(i)).getPath();
            path.computeBounds(this.f1911LLlI1, false);
            this.f1910.set(matrix);
            this.f1910.preTranslate(0.0f, (-documentData.f3630iILLL1) * ILL.Ilil());
            this.f1910.preScale(f, f);
            path.transform(this.f1910);
            if (documentData.f24611ILL) {
                m2388iI1iI(path, this.f23040llI, canvas);
                m2388iI1iI(path, this.f1906l1IIi1, canvas);
            } else {
                m2388iI1iI(path, this.f1906l1IIi1, canvas);
                m2388iI1iI(path, this.f23040llI, canvas);
            }
        }
    }

    @Override // com.airbnb.lottie.model.layer.IL1Iii, p075L11I.lLi1LL
    public void IL1Iii(RectF rectF, Matrix matrix, boolean z) {
        super.IL1Iii(rectF, matrix, z);
        rectF.set(0.0f, 0.0f, this.f1905ill.ILil().width(), this.f1905ill.ILil().height());
    }

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final String m2385L11(String str, int i) {
        int iCodePointAt = str.codePointAt(i);
        int iCharCount = Character.charCount(iCodePointAt) + i;
        while (iCharCount < str.length()) {
            int iCodePointAt2 = str.codePointAt(iCharCount);
            if (!iI(iCodePointAt2)) {
                break;
            }
            iCharCount += Character.charCount(iCodePointAt2);
            iCodePointAt = (iCodePointAt * 31) + iCodePointAt2;
        }
        long j = iCodePointAt;
        if (this.f1909iILLl.containsKey(j)) {
            return (String) this.f1909iILLl.get(j);
        }
        this.f1900L111.setLength(0);
        while (i < iCharCount) {
            int iCodePointAt3 = str.codePointAt(i);
            this.f1900L111.appendCodePoint(iCodePointAt3);
            i += Character.charCount(iCodePointAt3);
        }
        String string = this.f1900L111.toString();
        this.f1909iILLl.put(j, string);
        return string;
    }

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final void m2387LlIl(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() != 0) {
            if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
                return;
            }
            canvas.drawText(str, 0, str.length(), 0.0f, 0.0f, paint);
        }
    }

    public final boolean iI(int i) {
        if (Character.getType(i) != 16 && Character.getType(i) != 27 && Character.getType(i) != 6 && Character.getType(i) != 28 && Character.getType(i) != 8 && Character.getType(i) != 19) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final void m2388iI1iI(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() != 0) {
            if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
                return;
            }
            canvas.drawPath(path, paint);
        }
    }

    @Override // com.airbnb.lottie.model.layer.IL1Iii
    public void iIlLiL(Canvas canvas, Matrix matrix, int i) {
        int iIntValue;
        canvas.save();
        if (!this.f1901LIll.iIlL1()) {
            canvas.concat(matrix);
        }
        DocumentData documentData = (DocumentData) this.f1898IIi.mo16391IiL();
        p070Ll1.ILil iLil = (p070Ll1.ILil) this.f1905ill.m3656iILLL1().get(documentData.f24612ILil);
        if (iLil == null) {
            canvas.restore();
            return;
        }
        p247il.IL1Iii iL1Iii = this.f1899L11;
        if (iL1Iii != null) {
            this.f23040llI.setColor(((Integer) iL1Iii.mo16391IiL()).intValue());
        } else {
            p247il.IL1Iii iL1Iii2 = this.f1912;
            if (iL1Iii2 != null) {
                this.f23040llI.setColor(((Integer) iL1Iii2.mo16391IiL()).intValue());
            } else {
                this.f23040llI.setColor(documentData.f3628IiL);
            }
        }
        p247il.IL1Iii iL1Iii3 = this.f1896IIiI;
        if (iL1Iii3 != null) {
            this.f1906l1IIi1.setColor(((Integer) iL1Iii3.mo16391IiL()).intValue());
        } else {
            p247il.IL1Iii iL1Iii4 = this.f1902LlIl;
            if (iL1Iii4 != null) {
                this.f1906l1IIi1.setColor(((Integer) iL1Iii4.mo16391IiL()).intValue());
            } else {
                this.f1906l1IIi1.setColor(documentData.f3629L11I);
            }
        }
        if (this.f24652llliI.m16413IiL() == null) {
            iIntValue = 100;
        } else {
            iIntValue = ((Integer) this.f24652llliI.m16413IiL().mo16391IiL()).intValue();
        }
        int i2 = (iIntValue * 255) / 100;
        this.f23040llI.setAlpha(i2);
        this.f1906l1IIi1.setAlpha(i2);
        p247il.IL1Iii iL1Iii5 = this.f23039LLL;
        if (iL1Iii5 != null) {
            this.f1906l1IIi1.setStrokeWidth(((Float) iL1Iii5.mo16391IiL()).floatValue());
        } else {
            p247il.IL1Iii iL1Iii6 = this.f1907lliiI1;
            if (iL1Iii6 != null) {
                this.f1906l1IIi1.setStrokeWidth(((Float) iL1Iii6.mo16391IiL()).floatValue());
            } else {
                this.f1906l1IIi1.setStrokeWidth(documentData.f3632il * ILL.Ilil() * ILL.m10117iILLL1(matrix));
            }
        }
        if (this.f1901LIll.iIlL1()) {
            m2384ILLIi(documentData, matrix, iLil, canvas);
        } else {
            m2391li11(documentData, iLil, canvas);
        }
        canvas.restore();
    }

    @Override // com.airbnb.lottie.model.layer.IL1Iii, p070Ll1.lLi1LL
    /* JADX INFO: renamed from: l丨Li1LL */
    public void mo2379lLi1LL(Object obj, iIlLiL.I1I i1i) {
        super.mo2379lLi1LL(obj, i1i);
        if (obj == L1l.f24573IL1Iii) {
            p247il.IL1Iii iL1Iii = this.f1899L11;
            if (iL1Iii != null) {
                m3724(iL1Iii);
            }
            if (i1i == null) {
                this.f1899L11 = null;
                return;
            }
            lIlii lilii = new lIlii(i1i);
            this.f1899L11 = lilii;
            lilii.IL1Iii(this);
            m3713L11I(this.f1899L11);
            return;
        }
        if (obj == L1l.f24575ILil) {
            p247il.IL1Iii iL1Iii2 = this.f1896IIiI;
            if (iL1Iii2 != null) {
                m3724(iL1Iii2);
            }
            if (i1i == null) {
                this.f1896IIiI = null;
                return;
            }
            lIlii lilii2 = new lIlii(i1i);
            this.f1896IIiI = lilii2;
            lilii2.IL1Iii(this);
            m3713L11I(this.f1896IIiI);
            return;
        }
        if (obj == L1l.f24580iIi1) {
            p247il.IL1Iii iL1Iii3 = this.f23039LLL;
            if (iL1Iii3 != null) {
                m3724(iL1Iii3);
            }
            if (i1i == null) {
                this.f23039LLL = null;
                return;
            }
            lIlii lilii3 = new lIlii(i1i);
            this.f23039LLL = lilii3;
            lilii3.IL1Iii(this);
            m3713L11I(this.f23039LLL);
            return;
        }
        if (obj == L1l.f24581iIlLiL) {
            p247il.IL1Iii iL1Iii4 = this.f1895I1L11L;
            if (iL1Iii4 != null) {
                m3724(iL1Iii4);
            }
            if (i1i == null) {
                this.f1895I1L11L = null;
                return;
            }
            lIlii lilii4 = new lIlii(i1i);
            this.f1895I1L11L = lilii4;
            lilii4.IL1Iii(this);
            m3713L11I(this.f1895I1L11L);
            return;
        }
        if (obj == L1l.f3608) {
            p247il.IL1Iii iL1Iii5 = this.f1897ILLIi;
            if (iL1Iii5 != null) {
                m3724(iL1Iii5);
            }
            if (i1i == null) {
                this.f1897ILLIi = null;
                return;
            }
            lIlii lilii5 = new lIlii(i1i);
            this.f1897ILLIi = lilii5;
            lilii5.IL1Iii(this);
            m3713L11I(this.f1897ILLIi);
            return;
        }
        if (obj == L1l.f3597ill) {
            p247il.IL1Iii iL1Iii6 = this.f1908li11;
            if (iL1Iii6 != null) {
                m3724(iL1Iii6);
            }
            if (i1i == null) {
                this.f1908li11 = null;
                return;
            }
            lIlii lilii6 = new lIlii(i1i);
            this.f1908li11 = lilii6;
            lilii6.IL1Iii(this);
            m3713L11I(this.f1908li11);
            return;
        }
        if (obj == L1l.f3589L11) {
            this.f1898IIi.m16407llL1ii(i1i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0085 A[LOOP:0: B:17:0x0083->B:18:0x0085, LOOP_END] */
    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m2391li11(com.airbnb.lottie.model.DocumentData r8, p070Ll1.ILil r9, android.graphics.Canvas r10) {
        /*
            r7 = this;
            android.graphics.Typeface r9 = r7.m2386LIl(r9)
            if (r9 != 0) goto L8
            goto Lb9
        L8:
            java.lang.String r0 = r8.f24610IL1Iii
            com.airbnb.lottie.丨丨LLlI1 r1 = r7.f1901LIll
            r1.m3774I1L11L()
            android.graphics.Paint r1 = r7.f23040llI
            r1.setTypeface(r9)
            丨il.IL1Iii r9 = r7.f1897ILLIi
            if (r9 == 0) goto L23
            java.lang.Object r9 = r9.mo16391IiL()
            java.lang.Float r9 = (java.lang.Float) r9
            float r9 = r9.floatValue()
            goto L25
        L23:
            float r9 = r8.f24609I1I
        L25:
            android.graphics.Paint r1 = r7.f23040llI
            float r2 = iIi1.ILL.Ilil()
            float r2 = r2 * r9
            r1.setTextSize(r2)
            android.graphics.Paint r1 = r7.f1906l1IIi1
            android.graphics.Paint r2 = r7.f23040llI
            android.graphics.Typeface r2 = r2.getTypeface()
            r1.setTypeface(r2)
            android.graphics.Paint r1 = r7.f1906l1IIi1
            android.graphics.Paint r2 = r7.f23040llI
            float r2 = r2.getTextSize()
            r1.setTextSize(r2)
            float r1 = r8.f3631lLi1LL
            float r2 = iIi1.ILL.Ilil()
            float r1 = r1 * r2
            int r2 = r8.f24613Ilil
            float r2 = (float) r2
            r3 = 1092616192(0x41200000, float:10.0)
            float r2 = r2 / r3
            丨il.IL1Iii r3 = r7.f1895I1L11L
            if (r3 == 0) goto L62
            java.lang.Object r3 = r3.mo16391IiL()
            java.lang.Float r3 = (java.lang.Float) r3
            float r3 = r3.floatValue()
        L60:
            float r2 = r2 + r3
            goto L71
        L62:
            丨il.IL1Iii r3 = r7.f1904iI1iI
            if (r3 == 0) goto L71
            java.lang.Object r3 = r3.mo16391IiL()
            java.lang.Float r3 = (java.lang.Float) r3
            float r3 = r3.floatValue()
            goto L60
        L71:
            float r3 = iIi1.ILL.Ilil()
            float r2 = r2 * r3
            float r2 = r2 * r9
            r9 = 1120403456(0x42c80000, float:100.0)
            float r2 = r2 / r9
            java.util.List r9 = r7.m2389ili11(r0)
            int r0 = r9.size()
            r3 = 0
        L83:
            if (r3 >= r0) goto Lb9
            java.lang.Object r4 = r9.get(r3)
            java.lang.String r4 = (java.lang.String) r4
            android.graphics.Paint r5 = r7.f1906l1IIi1
            float r5 = r5.measureText(r4)
            int r6 = r4.length()
            int r6 = r6 + (-1)
            float r6 = (float) r6
            float r6 = r6 * r2
            float r5 = r5 + r6
            r10.save()
            com.airbnb.lottie.model.DocumentData$Justification r6 = r8.f3627IL
            r7.m2392(r6, r10, r5)
            int r5 = r0 + (-1)
            float r5 = (float) r5
            float r5 = r5 * r1
            r6 = 1073741824(0x40000000, float:2.0)
            float r5 = r5 / r6
            float r6 = (float) r3
            float r6 = r6 * r1
            float r6 = r6 - r5
            r5 = 0
            r10.translate(r5, r6)
            r7.LLL(r4, r8, r10, r2)
            r10.restore()
            int r3 = r3 + 1
            goto L83
        Lb9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Lil.C1285LLlI1.m2391li11(com.airbnb.lottie.model.DocumentData, Ll丨1.ILil, android.graphics.Canvas):void");
    }
}
