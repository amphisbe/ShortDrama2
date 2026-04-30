package p173llL1ii;

import com.airbnb.lottie.model.content.MergePaths;
import com.airbnb.lottie.parser.moshi.JsonReader;

/* JADX INFO: renamed from: ll丨L1ii.丨丨丨1丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class C1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final JsonReader.IL1Iii f31732IL1Iii = JsonReader.IL1Iii.IL1Iii("nm", "mm", "hd");

    public static MergePaths IL1Iii(JsonReader jsonReader) {
        String strLil = null;
        boolean zMo3745IiL = false;
        MergePaths.MergePathsMode mergePathsModeForId = null;
        while (jsonReader.mo3752iILLL1()) {
            int iIIlLiL = jsonReader.iIlLiL(f31732IL1Iii);
            if (iIIlLiL == 0) {
                strLil = jsonReader.Lil();
            } else if (iIIlLiL == 1) {
                mergePathsModeForId = MergePaths.MergePathsMode.forId(jsonReader.mo3750Ll1());
            } else if (iIIlLiL != 2) {
                jsonReader.I11li1();
                jsonReader.mo3757l();
            } else {
                zMo3745IiL = jsonReader.mo3745IiL();
            }
        }
        return new MergePaths(strLil, mergePathsModeForId, zMo3745IiL);
    }
}
