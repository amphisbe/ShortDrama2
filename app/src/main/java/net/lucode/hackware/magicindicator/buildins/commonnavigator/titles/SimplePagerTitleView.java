package net.lucode.hackware.magicindicator.buildins.commonnavigator.titles;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextUtils;
import android.widget.TextView;
import org.apache.commons.io.IOUtils;
import p253lIL.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class SimplePagerTitleView extends TextView implements ILil {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public int f18094ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public int f18095;

    public SimplePagerTitleView(Context context) {
        super(context, null);
        Ilil(context);
    }

    public void IL1Iii(int i, int i2, float f, boolean z) {
    }

    /* JADX INFO: renamed from: I丨L */
    public void mo8439IL(int i, int i2, float f, boolean z) {
    }

    private void Ilil(Context context) {
        setGravity(17);
        int iIL1Iii = p068Lli1l.ILil.IL1Iii(context, 10.0d);
        setPadding(iIL1Iii, 0, iIL1Iii, 0);
        setSingleLine();
        setEllipsize(TextUtils.TruncateAt.END);
    }

    public void I1I(int i, int i2) {
        setTextColor(this.f18094ill);
    }

    public void ILil(int i, int i2) {
        setTextColor(this.f18095);
    }

    @Override // p253lIL.ILil
    public int getContentLeft() {
        String string;
        Rect rect = new Rect();
        if (getText().toString().contains(IOUtils.LINE_SEPARATOR_UNIX)) {
            string = "";
            for (String str : getText().toString().split("\\n")) {
                if (str.length() > string.length()) {
                    string = str;
                }
            }
        } else {
            string = getText().toString();
        }
        getPaint().getTextBounds(string, 0, string.length(), rect);
        return (getLeft() + (getWidth() / 2)) - (rect.width() / 2);
    }

    @Override // p253lIL.ILil
    public int getContentRight() {
        String string;
        Rect rect = new Rect();
        if (getText().toString().contains(IOUtils.LINE_SEPARATOR_UNIX)) {
            string = "";
            for (String str : getText().toString().split("\\n")) {
                if (str.length() > string.length()) {
                    string = str;
                }
            }
        } else {
            string = getText().toString();
        }
        getPaint().getTextBounds(string, 0, string.length(), rect);
        return getLeft() + (getWidth() / 2) + (rect.width() / 2);
    }

    public int getNormalColor() {
        return this.f18095;
    }

    public int getSelectedColor() {
        return this.f18094ill;
    }

    public void setNormalColor(int i) {
        this.f18095 = i;
    }

    public void setSelectedColor(int i) {
        this.f18094ill = i;
    }

    @Override // p253lIL.ILil
    public int getContentBottom() {
        Paint.FontMetrics fontMetrics = getPaint().getFontMetrics();
        return (int) ((getHeight() / 2) + ((fontMetrics.bottom - fontMetrics.top) / 2.0f));
    }

    @Override // p253lIL.ILil
    public int getContentTop() {
        Paint.FontMetrics fontMetrics = getPaint().getFontMetrics();
        return (int) ((getHeight() / 2) - ((fontMetrics.bottom - fontMetrics.top) / 2.0f));
    }
}
