package p139il1Li;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract /* synthetic */ class ILL {
    public static /* synthetic */ String I1I(int i) {
        return i == 1 ? "CLICK" : i == 2 ? "AUTO" : i == 3 ? "VIEW" : AbstractJsonLexerKt.NULL;
    }

    public static /* synthetic */ int ILil(int i) {
        if (i == 1) {
            return 3;
        }
        if (i == 2) {
            return 2;
        }
        if (i == 3) {
            return 1;
        }
        throw null;
    }

    public static /* synthetic */ int IL1Iii(int i) {
        if (i != 0) {
            return i - 1;
        }
        throw null;
    }
}
