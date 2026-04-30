package p173llL1ii;

import com.airbnb.lottie.L11I;
import com.airbnb.lottie.parser.moshi.JsonReader;
import iIi1.ILL;
import java.util.ArrayList;
import p152lIiI.C3653ILl;
import p152lIiI.C3654il;
import p152lIiI.iILLL1;
import p152lIiI.lIlii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class IL1Iii {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final JsonReader.IL1Iii f31683IL1Iii = JsonReader.IL1Iii.IL1Iii("k", "x", "y");

    public static C3654il IL1Iii(JsonReader jsonReader, L11I l11i) {
        ArrayList arrayList = new ArrayList();
        if (jsonReader.mo3755lIlii() == JsonReader.Token.BEGIN_ARRAY) {
            jsonReader.I1I();
            while (jsonReader.mo3752iILLL1()) {
                arrayList.add(LlLLL.IL1Iii(jsonReader, l11i));
            }
            jsonReader.Ilil();
            lL.ILil(arrayList);
        } else {
            arrayList.add(new iIlLiL.IL1Iii(iIlLiL.Ilil(jsonReader, ILL.Ilil())));
        }
        return new C3654il(arrayList);
    }

    public static lIlii ILil(JsonReader jsonReader, L11I l11i) {
        jsonReader.mo3744IL();
        C3654il c3654ilIL1Iii = null;
        iILLL1 iilll1Ilil = null;
        boolean z = false;
        iILLL1 iilll1Ilil2 = null;
        while (jsonReader.mo3755lIlii() != JsonReader.Token.END_OBJECT) {
            int iIIlLiL = jsonReader.iIlLiL(f31683IL1Iii);
            if (iIIlLiL != 0) {
                if (iIIlLiL != 1) {
                    if (iIIlLiL != 2) {
                        jsonReader.I11li1();
                        jsonReader.mo3757l();
                    } else if (jsonReader.mo3755lIlii() == JsonReader.Token.STRING) {
                        jsonReader.mo3757l();
                        z = true;
                    } else {
                        iilll1Ilil = IL.Ilil(jsonReader, l11i);
                    }
                } else if (jsonReader.mo3755lIlii() == JsonReader.Token.STRING) {
                    jsonReader.mo3757l();
                    z = true;
                } else {
                    iilll1Ilil2 = IL.Ilil(jsonReader, l11i);
                }
            } else {
                c3654ilIL1Iii = IL1Iii(jsonReader, l11i);
            }
        }
        jsonReader.mo3756lLi1LL();
        if (z) {
            l11i.IL1Iii("Lottie doesn't support expressions.");
        }
        if (c3654ilIL1Iii != null) {
            return c3654ilIL1Iii;
        }
        return new C3653ILl(iilll1Ilil2, iilll1Ilil);
    }
}
