package net.nightwhistler.htmlspanner.style;

import com.facebook.appevents.UserDataStore;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class StyleValue {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public Unit f32179I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public Integer f32180IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public Float f32181ILil;

    public enum Unit {
        PX,
        EM,
        PERCENTAGE
    }

    public StyleValue(int i) {
        this.f32179I1I = Unit.PX;
        this.f32180IL1Iii = Integer.valueOf(i);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static StyleValue m14253IL(String str) {
        if (str.equals("0")) {
            return new StyleValue(0.0f, Unit.EM);
        }
        if (str.endsWith("px")) {
            try {
                return new StyleValue(Integer.parseInt(str.substring(0, str.length() - 2)));
            } catch (NumberFormatException unused) {
                return null;
            }
        }
        if (str.endsWith("%")) {
            try {
                return new StyleValue(Integer.parseInt(str.substring(0, str.length() - 1)) / 100.0f, Unit.PERCENTAGE);
            } catch (NumberFormatException unused2) {
                return null;
            }
        }
        if (str.endsWith(UserDataStore.EMAIL)) {
            try {
                return new StyleValue(Float.parseFloat(str.substring(0, str.length() - 2)), Unit.EM);
            } catch (NumberFormatException unused3) {
            }
        }
        return null;
    }

    public Unit I1I() {
        return this.f32179I1I;
    }

    public float IL1Iii() {
        return this.f32181ILil.floatValue();
    }

    public int ILil() {
        return this.f32180IL1Iii.intValue();
    }

    public String toString() {
        if (this.f32180IL1Iii != null) {
            return "" + this.f32180IL1Iii + this.f32179I1I;
        }
        return "" + this.f32181ILil + this.f32179I1I;
    }

    public StyleValue(float f, Unit unit) {
        this.f32181ILil = Float.valueOf(f);
        this.f32179I1I = unit;
    }
}
