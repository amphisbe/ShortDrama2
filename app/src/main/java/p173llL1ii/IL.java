package p173llL1ii;

import com.airbnb.lottie.L11I;
import com.airbnb.lottie.parser.moshi.JsonReader;
import iIi1.ILL;
import java.util.List;
import p152lIiI.IiL;
import p152lIiI.Lil;
import p152lIiI.Ll1;
import p152lIiI.iILLL1;
import p152lIiI.lIiI;
import p152lIiI.lLi1LL;

/* JADX INFO: renamed from: ll丨L1ii.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class IL {
    public static List IL1Iii(JsonReader jsonReader, float f, L11I l11i, L11 l112) {
        return lL.IL1Iii(jsonReader, l11i, f, l112, false);
    }

    public static iILLL1 Ilil(JsonReader jsonReader, L11I l11i) {
        return m13682lLi1LL(jsonReader, l11i, true);
    }

    public static lLi1LL I1I(JsonReader jsonReader, L11I l11i) {
        return new lLi1LL(ILil(jsonReader, l11i, IiL.f31693IL1Iii));
    }

    public static lIiI ILL(JsonReader jsonReader, L11I l11i) {
        return new lIiI(IL1Iii(jsonReader, ILL.Ilil(), l11i, L1l.f31703IL1Iii));
    }

    public static List ILil(JsonReader jsonReader, L11I l11i, L11 l112) {
        return lL.IL1Iii(jsonReader, l11i, 1.0f, l112, false);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static Lil m13678IL(JsonReader jsonReader, L11I l11i) {
        return new Lil(ILil(jsonReader, l11i, C3700il.f31727IL1Iii));
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static p152lIiI.L11I m13679IiL(JsonReader jsonReader, L11I l11i) {
        return new p152lIiI.L11I(ILil(jsonReader, l11i, iIi1.f31706IL1Iii));
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static p152lIiI.ILL m13680L11I(JsonReader jsonReader, L11I l11i) {
        return new p152lIiI.ILL(lL.IL1Iii(jsonReader, l11i, ILL.Ilil(), LL1IL.f31696IL1Iii, true));
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static IiL m13681iILLL1(JsonReader jsonReader, L11I l11i, int i) {
        return new IiL(ILil(jsonReader, l11i, new LlLI1(i)));
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static iILLL1 m13682lLi1LL(JsonReader jsonReader, L11I l11i, boolean z) {
        return new iILLL1(IL1Iii(jsonReader, z ? ILL.Ilil() : 1.0f, l11i, lIiI.f31713IL1Iii));
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static Ll1 m13683il(JsonReader jsonReader, L11I l11i) {
        return new Ll1(ILil(jsonReader, l11i, l1IIi1.f31712IL1Iii));
    }
}
