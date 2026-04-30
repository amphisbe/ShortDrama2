package freemarker.core;

import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;

/* JADX INFO: renamed from: freemarker.core.Ii11丨I1丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class Ii11I1 implements ll11IIi {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final ll11IIi f29512IL1Iii = new Ii11I1();

    @Override // freemarker.core.ll11IIi
    public void IL1Iii(DecimalFormat decimalFormat, RoundingMode roundingMode) {
        decimalFormat.setRoundingMode(roundingMode);
    }

    @Override // freemarker.core.ll11IIi
    public void ILil(DecimalFormatSymbols decimalFormatSymbols, String str) {
        decimalFormatSymbols.setExponentSeparator(str);
    }
}
