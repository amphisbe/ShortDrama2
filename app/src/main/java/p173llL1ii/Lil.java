package p173llL1ii;

import com.airbnb.lottie.parser.moshi.JsonReader;
import p070Ll1.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class Lil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final JsonReader.IL1Iii f31697IL1Iii = JsonReader.IL1Iii.IL1Iii("fFamily", "fName", "fStyle", "ascent");

    public static ILil IL1Iii(JsonReader jsonReader) {
        jsonReader.mo3744IL();
        String strLil = null;
        String strLil2 = null;
        float fILL = 0.0f;
        String strLil3 = null;
        while (jsonReader.mo3752iILLL1()) {
            int iIIlLiL = jsonReader.iIlLiL(f31697IL1Iii);
            if (iIIlLiL != 0) {
                if (iIIlLiL != 1) {
                    if (iIIlLiL != 2) {
                        if (iIIlLiL != 3) {
                            jsonReader.I11li1();
                            jsonReader.mo3757l();
                        } else {
                            fILL = (float) jsonReader.ILL();
                        }
                    } else {
                        strLil2 = jsonReader.Lil();
                    }
                } else {
                    strLil3 = jsonReader.Lil();
                }
            } else {
                strLil = jsonReader.Lil();
            }
        }
        jsonReader.mo3756lLi1LL();
        return new ILil(strLil, strLil3, strLil2, fILL);
    }
}
