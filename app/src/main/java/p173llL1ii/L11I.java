package p173llL1ii;

import com.airbnb.lottie.parser.moshi.JsonReader;
import iIi1.iILLL1;
import p014ILl.I1I;

/* JADX INFO: renamed from: ll丨L1ii.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class L11I {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final JsonReader.IL1Iii f31705IL1Iii = JsonReader.IL1Iii.IL1Iii("ty", "d");

    public static I1I IL1Iii(JsonReader jsonReader, com.airbnb.lottie.L11I l11i) {
        I1I i1iIL1Iii;
        String strLil;
        jsonReader.mo3744IL();
        int iMo3750Ll1 = 2;
        while (true) {
            i1iIL1Iii = null;
            if (!jsonReader.mo3752iILLL1()) {
                strLil = null;
                break;
            }
            int iIIlLiL = jsonReader.iIlLiL(f31705IL1Iii);
            if (iIIlLiL == 0) {
                strLil = jsonReader.Lil();
                break;
            }
            if (iIIlLiL != 1) {
                jsonReader.I11li1();
                jsonReader.mo3757l();
            } else {
                iMo3750Ll1 = jsonReader.mo3750Ll1();
            }
        }
        if (strLil == null) {
            return null;
        }
        switch (strLil) {
            case "el":
                i1iIL1Iii = iILLL1.IL1Iii(jsonReader, l11i, iMo3750Ll1);
                break;
            case "fl":
                i1iIL1Iii = iILLl.IL1Iii(jsonReader, l11i);
                break;
            case "gf":
                i1iIL1Iii = llL1ii.IL1Iii(jsonReader, l11i);
                break;
            case "gr":
                i1iIL1Iii = IIi.IL1Iii(jsonReader, l11i);
                break;
            case "gs":
                i1iIL1Iii = lIlii.IL1Iii(jsonReader, l11i);
                break;
            case "mm":
                i1iIL1Iii = C1.IL1Iii(jsonReader);
                l11i.IL1Iii("Animation contains merge paths. Merge paths are only supported on KitKat+ and must be manually enabled by calling enableMergePathsForKitKatAndAbove().");
                break;
            case "rc":
                i1iIL1Iii = AbstractC3701LLlI1.IL1Iii(jsonReader, l11i);
                break;
            case "rd":
                i1iIL1Iii = llI.IL1Iii(jsonReader, l11i);
                break;
            case "rp":
                i1iIL1Iii = AbstractC1107.IL1Iii(jsonReader, l11i);
                break;
            case "sh":
                i1iIL1Iii = LIll.IL1Iii(jsonReader, l11i);
                break;
            case "sr":
                i1iIL1Iii = L111.IL1Iii(jsonReader, l11i, iMo3750Ll1);
                break;
            case "st":
                i1iIL1Iii = AbstractC3698ill.IL1Iii(jsonReader, l11i);
                break;
            case "tm":
                i1iIL1Iii = AbstractC1108.IL1Iii(jsonReader, l11i);
                break;
            case "tr":
                i1iIL1Iii = I1I.m13675iILLL1(jsonReader, l11i);
                break;
            default:
                iILLL1.I1I("Unknown shape type " + strLil);
                break;
        }
        while (jsonReader.mo3752iILLL1()) {
            jsonReader.mo3757l();
        }
        jsonReader.mo3756lLi1LL();
        return i1iIL1Iii;
    }
}
