package com.novelah.widget;

import android.content.Context;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.Choreographer;
import androidx.appcompat.widget.AppCompatTextView;
import com.smartdigimkt.d2.a;
import com.thinkup.core.common.n.mo;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.io.FilenameUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class FastCountingTextView extends AppCompatTextView {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public long f13162I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public String f13163IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public long f13164ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public String f13165L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public double f28932LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public String f13166LlIl;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final Choreographer.FrameCallback f28933i1;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public double f13167iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final Choreographer f28934iIilII1;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public String f13168ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public double f13169lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public DecimalFormat f13170li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public String f13171;

    public class IL1Iii implements Choreographer.FrameCallback {
        public IL1Iii() {
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j) {
            FastCountingTextView.this.m8581Ll1();
        }
    }

    public FastCountingTextView(Context context) {
        super(context);
        this.f13171 = "";
        this.f13165L11 = "";
        this.f13166LlIl = "";
        this.f13163IIiI = "";
        this.f28932LLL = 0.0d;
        this.f13167iI1iI = 0.0d;
        this.f28934iIilII1 = Choreographer.getInstance();
        this.f28933i1 = new IL1Iii();
    }

    public final void ILL(String str) {
        this.f13171 = "";
        this.f13165L11 = "";
        this.f13166LlIl = "";
        this.f13163IIiI = "";
        Matcher matcher = Pattern.compile("([\\s\\S]*?)([-+]?[\\d.,]+)\\s*([a-zA-Z%]*)?([\\s\\S]*)").matcher(str);
        if (matcher.matches()) {
            this.f13171 = matcher.group(1);
            this.f13166LlIl = matcher.group(2);
            this.f13163IIiI = matcher.group(3);
            this.f13165L11 = matcher.group(4);
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final void m8580IiL(String str, double d, long j) {
        if (str == null || str.length() == 0) {
            return;
        }
        CharSequence text = getText();
        if (text == null || !str.contentEquals(text)) {
            this.f13168ill = str;
            ILL(str);
            this.f28932LLL = m8585il(this.f13166LlIl);
            this.f13170li11 = m8582L11I(str);
            this.f28934iIilII1.removeFrameCallback(this.f28933i1);
            this.f13169lliiI1 = d;
            this.f13167iI1iI = d;
            this.f13164ILLIi = Math.max(1L, j);
            this.f13162I1L11L = SystemClock.uptimeMillis();
            this.f28934iIilII1.postFrameCallback(this.f28933i1);
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m8583iILLL1(String str, long j) {
        if (j <= 0) {
            j = 1500;
        }
        this.f13167iI1iI = 0.0d;
        m8580IiL(str, 0.0d, j);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m8584lLi1LL(String str, long j) {
        if (j <= 0) {
            j = 1500;
        }
        m8580IiL(str, this.f13167iI1iI, j);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0022  */
    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final double m8585il(java.lang.String r7) {
        /*
            r6 = this;
            r0 = 0
            if (r7 == 0) goto L4d
            boolean r2 = r7.isEmpty()
            if (r2 == 0) goto Lb
            goto L4d
        Lb:
            java.lang.String r2 = "."
            boolean r3 = r7.contains(r2)
            java.lang.String r4 = ","
            boolean r5 = r7.contains(r4)
            if (r3 == 0) goto L1e
            if (r5 != 0) goto L1e
        L1b:
            r3 = r4
            r4 = r2
            goto L35
        L1e:
            if (r5 == 0) goto L24
            if (r3 != 0) goto L24
        L22:
            r3 = r2
            goto L35
        L24:
            if (r3 == 0) goto L33
            if (r5 == 0) goto L33
            int r3 = r7.lastIndexOf(r2)
            int r5 = r7.lastIndexOf(r4)
            if (r3 <= r5) goto L1b
            goto L22
        L33:
            r4 = 0
            r3 = r4
        L35:
            if (r4 == 0) goto L3d
            java.lang.String r5 = ""
            java.lang.String r7 = r7.replace(r4, r5)
        L3d:
            if (r3 == 0) goto L49
            boolean r4 = r3.equals(r2)
            if (r4 != 0) goto L49
            java.lang.String r7 = r7.replace(r3, r2)
        L49:
            double r0 = java.lang.Double.parseDouble(r7)     // Catch: java.lang.Exception -> L4d
        L4d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.novelah.widget.FastCountingTextView.m8585il(java.lang.String):double");
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final void m8581Ll1() {
        double dMin = Math.min(1.0d, (SystemClock.uptimeMillis() - this.f13162I1L11L) / this.f13164ILLIi);
        double d = this.f13169lliiI1;
        double d2 = this.f28932LLL;
        double d3 = ((d2 - d) * dMin) + d;
        double dMax = Math.max(1.0d, Math.abs(d2 - d) / 200.0d);
        if (Math.abs(d3 - this.f13167iI1iI) > dMax) {
            double d4 = this.f13167iI1iI;
            if (d3 <= d4) {
                dMax = -dMax;
            }
            d3 = d4 + dMax;
        }
        this.f13167iI1iI = d3;
        setText(this.f13171 + this.f13170li11.format(this.f13167iI1iI) + this.f13163IIiI + this.f13165L11);
        if (dMin < 1.0d) {
            this.f28934iIilII1.postFrameCallback(this.f28933i1);
        } else {
            this.f13167iI1iI = this.f28932LLL;
            setText(this.f13168ill);
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final DecimalFormat m8582L11I(String str) {
        if (a.X.equals(Locale.getDefault().getLanguage())) {
            DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
            decimalFormatSymbols.setGroupingSeparator(AbstractJsonLexerKt.COMMA);
            decimalFormatSymbols.setDecimalSeparator(FilenameUtils.EXTENSION_SEPARATOR);
            DecimalFormat decimalFormat = new DecimalFormat();
            decimalFormat.setDecimalFormatSymbols(decimalFormatSymbols);
            decimalFormat.setGroupingUsed(true);
            decimalFormat.setGroupingSize(3);
            int iIndexOf = str.indexOf(46);
            if (iIndexOf >= 0) {
                int length = (str.length() - iIndexOf) - 1;
                decimalFormat.setMinimumFractionDigits(length);
                decimalFormat.setMaximumFractionDigits(length);
                return decimalFormat;
            }
            decimalFormat.setMinimumFractionDigits(0);
            decimalFormat.setMaximumFractionDigits(0);
            return decimalFormat;
        }
        DecimalFormatSymbols decimalFormatSymbols2 = new DecimalFormatSymbols(Locale.getDefault());
        boolean zContains = str.contains(mo.ono);
        boolean zContains2 = str.contains(",");
        if (zContains && !zContains2) {
            decimalFormatSymbols2.setGroupingSeparator(FilenameUtils.EXTENSION_SEPARATOR);
            decimalFormatSymbols2.setDecimalSeparator(AbstractJsonLexerKt.COMMA);
        } else if ((zContains2 && !zContains) || !zContains || !zContains2 || str.lastIndexOf(mo.ono) > str.lastIndexOf(",")) {
            decimalFormatSymbols2.setGroupingSeparator(AbstractJsonLexerKt.COMMA);
            decimalFormatSymbols2.setDecimalSeparator(FilenameUtils.EXTENSION_SEPARATOR);
        } else {
            decimalFormatSymbols2.setGroupingSeparator(FilenameUtils.EXTENSION_SEPARATOR);
            decimalFormatSymbols2.setDecimalSeparator(AbstractJsonLexerKt.COMMA);
        }
        DecimalFormat decimalFormat2 = new DecimalFormat();
        decimalFormat2.setDecimalFormatSymbols(decimalFormatSymbols2);
        decimalFormat2.setGroupingUsed(true);
        decimalFormat2.setGroupingSize(3);
        String[] strArrSplit = str.split("\\Q" + String.valueOf(decimalFormatSymbols2.getDecimalSeparator()) + "\\E");
        if (strArrSplit.length == 2) {
            int length2 = strArrSplit[1].length();
            decimalFormat2.setMinimumFractionDigits(length2);
            decimalFormat2.setMaximumFractionDigits(length2);
            return decimalFormat2;
        }
        decimalFormat2.setMinimumFractionDigits(0);
        decimalFormat2.setMaximumFractionDigits(0);
        return decimalFormat2;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f28934iIilII1.removeFrameCallback(this.f28933i1);
    }

    public FastCountingTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f13171 = "";
        this.f13165L11 = "";
        this.f13166LlIl = "";
        this.f13163IIiI = "";
        this.f28932LLL = 0.0d;
        this.f13167iI1iI = 0.0d;
        this.f28934iIilII1 = Choreographer.getInstance();
        this.f28933i1 = new IL1Iii();
    }

    public FastCountingTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f13171 = "";
        this.f13165L11 = "";
        this.f13166LlIl = "";
        this.f13163IIiI = "";
        this.f28932LLL = 0.0d;
        this.f13167iI1iI = 0.0d;
        this.f28934iIilII1 = Choreographer.getInstance();
        this.f28933i1 = new IL1Iii();
    }
}
