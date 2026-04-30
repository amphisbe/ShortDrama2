package p173llL1ii;

import com.airbnb.lottie.L11I;
import com.airbnb.lottie.parser.moshi.JsonReader;
import p014ILl.IiL;
import p152lIiI.iILLL1;
import p152lIiI.llL1ii;

/* JADX INFO: renamed from: ll丨L1ii.丨丨, reason: contains not printable characters */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class AbstractC1107 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final JsonReader.IL1Iii f31730IL1Iii = JsonReader.IL1Iii.IL1Iii("nm", "c", "o", "tr", "hd");

    public static IiL IL1Iii(JsonReader jsonReader, L11I l11i) {
        String strLil = null;
        iILLL1 iilll1M13682lLi1LL = null;
        iILLL1 iilll1M13682lLi1LL2 = null;
        llL1ii lll1iiM13675iILLL1 = null;
        boolean zMo3745IiL = false;
        while (jsonReader.mo3752iILLL1()) {
            int iIIlLiL = jsonReader.iIlLiL(f31730IL1Iii);
            if (iIIlLiL == 0) {
                strLil = jsonReader.Lil();
            } else if (iIIlLiL == 1) {
                iilll1M13682lLi1LL = IL.m13682lLi1LL(jsonReader, l11i, false);
            } else if (iIIlLiL == 2) {
                iilll1M13682lLi1LL2 = IL.m13682lLi1LL(jsonReader, l11i, false);
            } else if (iIIlLiL == 3) {
                lll1iiM13675iILLL1 = I1I.m13675iILLL1(jsonReader, l11i);
            } else if (iIIlLiL != 4) {
                jsonReader.mo3757l();
            } else {
                zMo3745IiL = jsonReader.mo3745IiL();
            }
        }
        return new IiL(strLil, iilll1M13682lLi1LL, iilll1M13682lLi1LL2, lll1iiM13675iILLL1, zMo3745IiL);
    }
}
