package p173llL1ii;

import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.JsonReader;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class LL1IL implements L11 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final LL1IL f31696IL1Iii = new LL1IL();

    @Override // p173llL1ii.L11
    /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
    public PointF IL1Iii(JsonReader jsonReader, float f) {
        JsonReader.Token tokenMo3755lIlii = jsonReader.mo3755lIlii();
        if (tokenMo3755lIlii == JsonReader.Token.BEGIN_ARRAY) {
            return iIlLiL.Ilil(jsonReader, f);
        }
        if (tokenMo3755lIlii == JsonReader.Token.BEGIN_OBJECT) {
            return iIlLiL.Ilil(jsonReader, f);
        }
        if (tokenMo3755lIlii == JsonReader.Token.NUMBER) {
            PointF pointF = new PointF(((float) jsonReader.ILL()) * f, ((float) jsonReader.ILL()) * f);
            while (jsonReader.mo3752iILLL1()) {
                jsonReader.mo3757l();
            }
            return pointF;
        }
        throw new IllegalArgumentException("Cannot convert json to point. Next token is " + tokenMo3755lIlii);
    }
}
