package p173llL1ii;

import com.airbnb.lottie.L11I;
import com.airbnb.lottie.model.content.PolystarShape;
import com.airbnb.lottie.parser.moshi.JsonReader;
import p152lIiI.iILLL1;
import p152lIiI.lIlii;

/* JADX INFO: renamed from: ll丨L1ii.L11丨丨丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class L111 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final JsonReader.IL1Iii f31694IL1Iii = JsonReader.IL1Iii.IL1Iii("nm", "sy", "pt", "p", "r", "or", "os", "ir", "is", "hd", "d");

    public static PolystarShape IL1Iii(JsonReader jsonReader, L11I l11i, int i) {
        boolean zMo3745IiL = false;
        boolean z = i == 3;
        String strLil = null;
        PolystarShape.Type typeForValue = null;
        iILLL1 iilll1M13682lLi1LL = null;
        lIlii liliiILil = null;
        iILLL1 iilll1M13682lLi1LL2 = null;
        iILLL1 iilll1Ilil = null;
        iILLL1 iilll1Ilil2 = null;
        iILLL1 iilll1M13682lLi1LL3 = null;
        iILLL1 iilll1M13682lLi1LL4 = null;
        while (jsonReader.mo3752iILLL1()) {
            switch (jsonReader.iIlLiL(f31694IL1Iii)) {
                case 0:
                    strLil = jsonReader.Lil();
                    break;
                case 1:
                    typeForValue = PolystarShape.Type.forValue(jsonReader.mo3750Ll1());
                    break;
                case 2:
                    iilll1M13682lLi1LL = IL.m13682lLi1LL(jsonReader, l11i, false);
                    break;
                case 3:
                    liliiILil = IL1Iii.ILil(jsonReader, l11i);
                    break;
                case 4:
                    iilll1M13682lLi1LL2 = IL.m13682lLi1LL(jsonReader, l11i, false);
                    break;
                case 5:
                    iilll1Ilil2 = IL.Ilil(jsonReader, l11i);
                    break;
                case 6:
                    iilll1M13682lLi1LL4 = IL.m13682lLi1LL(jsonReader, l11i, false);
                    break;
                case 7:
                    iilll1Ilil = IL.Ilil(jsonReader, l11i);
                    break;
                case 8:
                    iilll1M13682lLi1LL3 = IL.m13682lLi1LL(jsonReader, l11i, false);
                    break;
                case 9:
                    zMo3745IiL = jsonReader.mo3745IiL();
                    break;
                case 10:
                    z = jsonReader.mo3750Ll1() == 3;
                    break;
                default:
                    jsonReader.I11li1();
                    jsonReader.mo3757l();
                    break;
            }
        }
        return new PolystarShape(strLil, typeForValue, iilll1M13682lLi1LL, liliiILil, iilll1M13682lLi1LL2, iilll1Ilil, iilll1Ilil2, iilll1M13682lLi1LL3, iilll1M13682lLi1LL4, zMo3745IiL, z);
    }
}
