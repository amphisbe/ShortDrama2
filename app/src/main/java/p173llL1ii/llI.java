package p173llL1ii;

import com.airbnb.lottie.parser.moshi.JsonReader;
import p014ILl.L11I;
import p152lIiI.iILLL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class llI {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final JsonReader.IL1Iii f31718IL1Iii = JsonReader.IL1Iii.IL1Iii("nm", "r", "hd");

    public static L11I IL1Iii(JsonReader jsonReader, com.airbnb.lottie.L11I l11i) {
        boolean zMo3745IiL = false;
        String strLil = null;
        iILLL1 iilll1M13682lLi1LL = null;
        while (jsonReader.mo3752iILLL1()) {
            int iIIlLiL = jsonReader.iIlLiL(f31718IL1Iii);
            if (iIIlLiL == 0) {
                strLil = jsonReader.Lil();
            } else if (iIIlLiL == 1) {
                iilll1M13682lLi1LL = IL.m13682lLi1LL(jsonReader, l11i, true);
            } else if (iIIlLiL != 2) {
                jsonReader.mo3757l();
            } else {
                zMo3745IiL = jsonReader.mo3745IiL();
            }
        }
        if (zMo3745IiL) {
            return null;
        }
        return new L11I(strLil, iilll1M13682lLi1LL);
    }
}
