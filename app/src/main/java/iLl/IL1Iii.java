package ILL;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import iIi1.iILLL1;
import java.util.HashMap;
import java.util.Map;
import p070Ll1.L11I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class IL1Iii {

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final AssetManager f246IL;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final L11I f21345IL1Iii = new L11I();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Map f21346ILil = new HashMap();

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final Map f21344I1I = new HashMap();

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public String f21347Ilil = ".ttf";

    public void I1I(com.airbnb.lottie.IL1Iii iL1Iii) {
    }

    public final Typeface IL1Iii(String str) {
        Typeface typeface = (Typeface) this.f21344I1I.get(str);
        if (typeface != null) {
            return typeface;
        }
        Typeface typefaceCreateFromAsset = Typeface.createFromAsset(this.f246IL, "fonts/" + str + this.f21347Ilil);
        this.f21344I1I.put(str, typefaceCreateFromAsset);
        return typefaceCreateFromAsset;
    }

    public Typeface ILil(String str, String str2) {
        this.f21345IL1Iii.ILil(str, str2);
        Typeface typeface = (Typeface) this.f21346ILil.get(this.f21345IL1Iii);
        if (typeface != null) {
            return typeface;
        }
        Typeface typefaceM329IL = m329IL(IL1Iii(str), str2);
        this.f21346ILil.put(this.f21345IL1Iii, typefaceM329IL);
        return typefaceM329IL;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final Typeface m329IL(Typeface typeface, String str) {
        boolean zContains = str.contains("Italic");
        boolean zContains2 = str.contains("Bold");
        int i = (zContains && zContains2) ? 3 : zContains ? 2 : zContains2 ? 1 : 0;
        return typeface.getStyle() == i ? typeface : Typeface.create(typeface, i);
    }

    public IL1Iii(Drawable.Callback callback, com.airbnb.lottie.IL1Iii iL1Iii) {
        if (!(callback instanceof View)) {
            iILLL1.I1I("LottieDrawable must be inside of a view for images to work.");
            this.f246IL = null;
        } else {
            this.f246IL = ((View) callback).getContext().getAssets();
        }
    }
}
