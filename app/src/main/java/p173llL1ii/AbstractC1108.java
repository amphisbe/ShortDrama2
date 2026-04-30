package p173llL1ii;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.airbnb.lottie.L11I;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.parser.moshi.JsonReader;
import p152lIiI.iILLL1;

/* JADX INFO: renamed from: ll丨L1ii.丨丨丨丨, reason: contains not printable characters */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class AbstractC1108 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final JsonReader.IL1Iii f31733IL1Iii = JsonReader.IL1Iii.IL1Iii(CmcdData.STREAMING_FORMAT_SS, "e", "o", "nm", "m", "hd");

    public static ShapeTrimPath IL1Iii(JsonReader jsonReader, L11I l11i) {
        String strLil = null;
        ShapeTrimPath.Type typeForId = null;
        iILLL1 iilll1M13682lLi1LL = null;
        iILLL1 iilll1M13682lLi1LL2 = null;
        iILLL1 iilll1M13682lLi1LL3 = null;
        boolean zMo3745IiL = false;
        while (jsonReader.mo3752iILLL1()) {
            int iIIlLiL = jsonReader.iIlLiL(f31733IL1Iii);
            if (iIIlLiL == 0) {
                iilll1M13682lLi1LL = IL.m13682lLi1LL(jsonReader, l11i, false);
            } else if (iIIlLiL == 1) {
                iilll1M13682lLi1LL2 = IL.m13682lLi1LL(jsonReader, l11i, false);
            } else if (iIIlLiL == 2) {
                iilll1M13682lLi1LL3 = IL.m13682lLi1LL(jsonReader, l11i, false);
            } else if (iIIlLiL == 3) {
                strLil = jsonReader.Lil();
            } else if (iIIlLiL == 4) {
                typeForId = ShapeTrimPath.Type.forId(jsonReader.mo3750Ll1());
            } else if (iIIlLiL != 5) {
                jsonReader.mo3757l();
            } else {
                zMo3745IiL = jsonReader.mo3745IiL();
            }
        }
        return new ShapeTrimPath(strLil, typeForId, iilll1M13682lLi1LL, iilll1M13682lLi1LL2, iilll1M13682lLi1LL3, zMo3745IiL);
    }
}
