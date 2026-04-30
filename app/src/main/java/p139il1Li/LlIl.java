package p139il1Li;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: renamed from: i丨l1Li.LlIl丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract /* synthetic */ class LlIl {
    public static /* synthetic */ String I1I(int i) {
        if (i == 1) {
            return "IGNORE";
        }
        if (i == 2) {
            return "APP_TO_BACKGROUND_ANY";
        }
        if (i == 3) {
            return "APP_TO_BACKGROUND_MATCH_PACKAGE";
        }
        if (i == 4) {
            return "APP_TO_FOREGROUND";
        }
        if (i == 5) {
            return "APP_TO_FOREGROUND_NO_CLOSE";
        }
        throw null;
    }

    public static final boolean ILil(int i) {
        return i == 4 || i == 5;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static /* synthetic */ String m11092IL(int i) {
        return i == 1 ? "IGNORE" : i == 2 ? "APP_TO_BACKGROUND_ANY" : i == 3 ? "APP_TO_BACKGROUND_MATCH_PACKAGE" : i == 4 ? "APP_TO_FOREGROUND" : i == 5 ? "APP_TO_FOREGROUND_NO_CLOSE" : AbstractJsonLexerKt.NULL;
    }

    public static /* synthetic */ int IL1Iii(int i) {
        if (i != 0) {
            return i - 1;
        }
        throw null;
    }
}
