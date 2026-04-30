package p173llL1ii;

import com.airbnb.lottie.L11I;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.util.ArrayList;
import p014ILl.Ll1;
import p070Ll1.I1I;

/* JADX INFO: renamed from: ll丨L1ii.IL丨丨l, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class AbstractC3697ILl {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final JsonReader.IL1Iii f31690IL1Iii = JsonReader.IL1Iii.IL1Iii("ch", "size", "w", "style", "fFamily", "data");

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final JsonReader.IL1Iii f31691ILil = JsonReader.IL1Iii.IL1Iii("shapes");

    public static I1I IL1Iii(JsonReader jsonReader, L11I l11i) {
        ArrayList arrayList = new ArrayList();
        jsonReader.mo3744IL();
        double dILL = 0.0d;
        String strLil = null;
        String strLil2 = null;
        char cCharAt = 0;
        double dILL2 = 0.0d;
        while (jsonReader.mo3752iILLL1()) {
            int iIIlLiL = jsonReader.iIlLiL(f31690IL1Iii);
            if (iIIlLiL == 0) {
                cCharAt = jsonReader.Lil().charAt(0);
            } else if (iIIlLiL == 1) {
                dILL2 = jsonReader.ILL();
            } else if (iIIlLiL == 2) {
                dILL = jsonReader.ILL();
            } else if (iIIlLiL == 3) {
                strLil = jsonReader.Lil();
            } else if (iIIlLiL == 4) {
                strLil2 = jsonReader.Lil();
            } else if (iIIlLiL != 5) {
                jsonReader.I11li1();
                jsonReader.mo3757l();
            } else {
                jsonReader.mo3744IL();
                while (jsonReader.mo3752iILLL1()) {
                    if (jsonReader.iIlLiL(f31691ILil) != 0) {
                        jsonReader.I11li1();
                        jsonReader.mo3757l();
                    } else {
                        jsonReader.I1I();
                        while (jsonReader.mo3752iILLL1()) {
                            arrayList.add((Ll1) L11I.IL1Iii(jsonReader, l11i));
                        }
                        jsonReader.Ilil();
                    }
                }
                jsonReader.mo3756lLi1LL();
            }
        }
        jsonReader.mo3756lLi1LL();
        return new I1I(arrayList, cCharAt, dILL2, dILL, strLil, strLil2);
    }
}
