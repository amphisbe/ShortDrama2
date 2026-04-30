package p173llL1ii;

import com.airbnb.lottie.L11I;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.util.ArrayList;
import p014ILl.I1I;
import p014ILl.Ll1;

/* JADX INFO: renamed from: ll丨L1ii.I丨Ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class IIi {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final JsonReader.IL1Iii f31692IL1Iii = JsonReader.IL1Iii.IL1Iii("nm", "hd", "it");

    public static Ll1 IL1Iii(JsonReader jsonReader, L11I l11i) {
        ArrayList arrayList = new ArrayList();
        String strLil = null;
        boolean zMo3745IiL = false;
        while (jsonReader.mo3752iILLL1()) {
            int iIIlLiL = jsonReader.iIlLiL(f31692IL1Iii);
            if (iIIlLiL == 0) {
                strLil = jsonReader.Lil();
            } else if (iIIlLiL == 1) {
                zMo3745IiL = jsonReader.mo3745IiL();
            } else if (iIIlLiL != 2) {
                jsonReader.mo3757l();
            } else {
                jsonReader.I1I();
                while (jsonReader.mo3752iILLL1()) {
                    I1I i1iIL1Iii = L11I.IL1Iii(jsonReader, l11i);
                    if (i1iIL1Iii != null) {
                        arrayList.add(i1iIL1Iii);
                    }
                }
                jsonReader.Ilil();
            }
        }
        return new Ll1(strLil, arrayList, zMo3745IiL);
    }
}
