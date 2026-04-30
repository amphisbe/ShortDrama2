package p173llL1ii;

import com.airbnb.lottie.L11I;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.smartdigimkt.o1.b;
import p152lIiI.LlLI1;
import p152lIiI.iILLL1;
import p152lIiI.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract class ILil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final JsonReader.IL1Iii f31688IL1Iii = JsonReader.IL1Iii.IL1Iii("a");

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final JsonReader.IL1Iii f31689ILil = JsonReader.IL1Iii.IL1Iii("fc", b.f29305I1, "sw", "t");

    public static LlLI1 IL1Iii(JsonReader jsonReader, L11I l11i) {
        jsonReader.mo3744IL();
        LlLI1 llLI1ILil = null;
        while (jsonReader.mo3752iILLL1()) {
            if (jsonReader.iIlLiL(f31688IL1Iii) != 0) {
                jsonReader.I11li1();
                jsonReader.mo3757l();
            } else {
                llLI1ILil = ILil(jsonReader, l11i);
            }
        }
        jsonReader.mo3756lLi1LL();
        if (llLI1ILil == null) {
            return new LlLI1(null, null, null, null);
        }
        return llLI1ILil;
    }

    public static LlLI1 ILil(JsonReader jsonReader, L11I l11i) {
        jsonReader.mo3744IL();
        lLi1LL lli1llI1I = null;
        lLi1LL lli1llI1I2 = null;
        iILLL1 iilll1Ilil = null;
        iILLL1 iilll1Ilil2 = null;
        while (jsonReader.mo3752iILLL1()) {
            int iIIlLiL = jsonReader.iIlLiL(f31689ILil);
            if (iIIlLiL != 0) {
                if (iIIlLiL != 1) {
                    if (iIIlLiL != 2) {
                        if (iIIlLiL != 3) {
                            jsonReader.I11li1();
                            jsonReader.mo3757l();
                        } else {
                            iilll1Ilil2 = IL.Ilil(jsonReader, l11i);
                        }
                    } else {
                        iilll1Ilil = IL.Ilil(jsonReader, l11i);
                    }
                } else {
                    lli1llI1I2 = IL.I1I(jsonReader, l11i);
                }
            } else {
                lli1llI1I = IL.I1I(jsonReader, l11i);
            }
        }
        jsonReader.mo3756lLi1LL();
        return new LlLI1(lli1llI1I, lli1llI1I2, iilll1Ilil, iilll1Ilil2);
    }
}
