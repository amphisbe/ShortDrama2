package com.robinhood.ticker;

import android.graphics.Paint;
import com.robinhood.ticker.TickerView;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class I1I {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public float f29119I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Paint f29120IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Map f29121ILil = new HashMap(256);

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public TickerView.ScrollingDirection f29122Ilil = TickerView.ScrollingDirection.ANY;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public float f13881IL;

    public float I1I(char c) {
        if (c == 0) {
            return 0.0f;
        }
        Float f = (Float) this.f29121ILil.get(Character.valueOf(c));
        if (f != null) {
            return f.floatValue();
        }
        float fMeasureText = this.f29120IL1Iii.measureText(Character.toString(c));
        this.f29121ILil.put(Character.valueOf(c), Float.valueOf(fMeasureText));
        return fMeasureText;
    }

    public float IL1Iii() {
        return this.f13881IL;
    }

    public float ILil() {
        return this.f29119I1I;
    }

    public void Ilil() {
        this.f29121ILil.clear();
        Paint.FontMetrics fontMetrics = this.f29120IL1Iii.getFontMetrics();
        float f = fontMetrics.bottom;
        float f2 = fontMetrics.top;
        this.f29119I1I = f - f2;
        this.f13881IL = -f2;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public TickerView.ScrollingDirection m8923IL() {
        return this.f29122Ilil;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m8924lLi1LL(TickerView.ScrollingDirection scrollingDirection) {
        this.f29122Ilil = scrollingDirection;
    }

    public I1I(Paint paint) {
        this.f29120IL1Iii = paint;
        Ilil();
    }
}
