package p173llL1ii;

import com.airbnb.lottie.L11I;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.smartdigimkt.q0.b;
import p014ILl.lIiI;

/* JADX INFO: renamed from: ll丨L1ii.LI丨丨l丨l, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class LIll {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static JsonReader.IL1Iii f31695IL1Iii = JsonReader.IL1Iii.IL1Iii("nm", b.W0, "ks", "hd");

    public static lIiI IL1Iii(JsonReader jsonReader, L11I l11i) {
        String strLil = null;
        int iMo3750Ll1 = 0;
        boolean zMo3745IiL = false;
        p152lIiI.lIiI liiiILL = null;
        while (jsonReader.mo3752iILLL1()) {
            int iIIlLiL = jsonReader.iIlLiL(f31695IL1Iii);
            if (iIIlLiL == 0) {
                strLil = jsonReader.Lil();
            } else if (iIIlLiL == 1) {
                iMo3750Ll1 = jsonReader.mo3750Ll1();
            } else if (iIIlLiL == 2) {
                liiiILL = IL.ILL(jsonReader, l11i);
            } else if (iIIlLiL != 3) {
                jsonReader.mo3757l();
            } else {
                zMo3745IiL = jsonReader.mo3745IiL();
            }
        }
        return new lIiI(strLil, iMo3750Ll1, liiiILL, zMo3745IiL);
    }
}
