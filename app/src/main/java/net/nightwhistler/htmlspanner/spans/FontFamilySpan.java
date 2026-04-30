package net.nightwhistler.htmlspanner.spans;

import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.TypefaceSpan;
import org.apache.commons.io.IOUtils;
import p081LllI.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class FontFamilySpan extends TypefaceSpan {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public boolean f18101L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final ILil f18102ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public boolean f18103;

    public final void IL1Iii(Paint paint, ILil iLil) {
        paint.setAntiAlias(true);
        paint.setTypeface(iLil.I1I());
        if (this.f18103) {
            if (iLil.m2851lLi1LL()) {
                paint.setFakeBoldText(true);
            } else {
                paint.setTypeface(iLil.ILil());
            }
        }
        if (this.f18101L11) {
            if (iLil.m2850iILLL1()) {
                paint.setTextSkewX(-0.25f);
            } else {
                paint.setTypeface(iLil.m2849IL());
            }
        }
        if (this.f18103 && this.f18101L11 && iLil.IL1Iii() != null) {
            paint.setTypeface(iLil.IL1Iii());
        }
    }

    public ILil I1I() {
        return this.f18102ill;
    }

    public boolean Ilil() {
        return this.f18103;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public void m14232IiL(boolean z) {
        this.f18103 = z;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m14233L11I(boolean z) {
        this.f18101L11 = z;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public boolean m14234iILLL1() {
        return this.f18101L11;
    }

    @Override // android.text.style.TypefaceSpan
    public String toString() {
        StringBuilder sb = new StringBuilder("{\n");
        sb.append("  font-family: " + this.f18102ill.Ilil() + IOUtils.LINE_SEPARATOR_UNIX);
        sb.append("  bold: " + Ilil() + IOUtils.LINE_SEPARATOR_UNIX);
        sb.append("  italic: " + m14234iILLL1() + IOUtils.LINE_SEPARATOR_UNIX);
        sb.append("}");
        return sb.toString();
    }

    @Override // android.text.style.TypefaceSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        IL1Iii(textPaint, this.f18102ill);
    }

    @Override // android.text.style.TypefaceSpan, android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint textPaint) {
        IL1Iii(textPaint, this.f18102ill);
    }

    public FontFamilySpan(ILil iLil) {
        super(iLil.Ilil());
        this.f18102ill = iLil;
    }
}
