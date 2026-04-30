package p173llL1ii;

import android.graphics.Color;
import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class iIlLiL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final JsonReader.IL1Iii f31707IL1Iii = JsonReader.IL1Iii.IL1Iii("x", "y");

    public static /* synthetic */ class IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final /* synthetic */ int[] f31708IL1Iii;

        static {
            int[] iArr = new int[JsonReader.Token.values().length];
            f31708IL1Iii = iArr;
            try {
                iArr[JsonReader.Token.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f31708IL1Iii[JsonReader.Token.BEGIN_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f31708IL1Iii[JsonReader.Token.BEGIN_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static PointF Ilil(JsonReader jsonReader, float f) {
        int i = IL1Iii.f31708IL1Iii[jsonReader.mo3755lIlii().ordinal()];
        if (i == 1) {
            return ILil(jsonReader, f);
        }
        if (i == 2) {
            return IL1Iii(jsonReader, f);
        }
        if (i == 3) {
            return I1I(jsonReader, f);
        }
        throw new IllegalArgumentException("Unknown point starts with " + jsonReader.mo3755lIlii());
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static List m13688lLi1LL(JsonReader jsonReader, float f) {
        ArrayList arrayList = new ArrayList();
        jsonReader.I1I();
        while (jsonReader.mo3755lIlii() == JsonReader.Token.BEGIN_ARRAY) {
            jsonReader.I1I();
            arrayList.add(Ilil(jsonReader, f));
            jsonReader.Ilil();
        }
        jsonReader.Ilil();
        return arrayList;
    }

    public static PointF I1I(JsonReader jsonReader, float f) {
        jsonReader.mo3744IL();
        float fM13687iILLL1 = 0.0f;
        float fM13687iILLL12 = 0.0f;
        while (jsonReader.mo3752iILLL1()) {
            int iIIlLiL = jsonReader.iIlLiL(f31707IL1Iii);
            if (iIIlLiL != 0) {
                if (iIIlLiL != 1) {
                    jsonReader.I11li1();
                    jsonReader.mo3757l();
                } else {
                    fM13687iILLL12 = m13687iILLL1(jsonReader);
                }
            } else {
                fM13687iILLL1 = m13687iILLL1(jsonReader);
            }
        }
        jsonReader.mo3756lLi1LL();
        return new PointF(fM13687iILLL1 * f, fM13687iILLL12 * f);
    }

    public static PointF IL1Iii(JsonReader jsonReader, float f) {
        jsonReader.I1I();
        float fILL = (float) jsonReader.ILL();
        float fILL2 = (float) jsonReader.ILL();
        while (jsonReader.mo3755lIlii() != JsonReader.Token.END_ARRAY) {
            jsonReader.mo3757l();
        }
        jsonReader.Ilil();
        return new PointF(fILL * f, fILL2 * f);
    }

    public static PointF ILil(JsonReader jsonReader, float f) {
        float fILL = (float) jsonReader.ILL();
        float fILL2 = (float) jsonReader.ILL();
        while (jsonReader.mo3752iILLL1()) {
            jsonReader.mo3757l();
        }
        return new PointF(fILL * f, fILL2 * f);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static int m13686IL(JsonReader jsonReader) {
        jsonReader.I1I();
        int iILL = (int) (jsonReader.ILL() * 255.0d);
        int iILL2 = (int) (jsonReader.ILL() * 255.0d);
        int iILL3 = (int) (jsonReader.ILL() * 255.0d);
        while (jsonReader.mo3752iILLL1()) {
            jsonReader.mo3757l();
        }
        jsonReader.Ilil();
        return Color.argb(255, iILL, iILL2, iILL3);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static float m13687iILLL1(JsonReader jsonReader) {
        JsonReader.Token tokenMo3755lIlii = jsonReader.mo3755lIlii();
        int i = IL1Iii.f31708IL1Iii[tokenMo3755lIlii.ordinal()];
        if (i != 1) {
            if (i == 2) {
                jsonReader.I1I();
                float fILL = (float) jsonReader.ILL();
                while (jsonReader.mo3752iILLL1()) {
                    jsonReader.mo3757l();
                }
                jsonReader.Ilil();
                return fILL;
            }
            throw new IllegalArgumentException("Unknown value for token of type " + tokenMo3755lIlii);
        }
        return (float) jsonReader.ILL();
    }
}
