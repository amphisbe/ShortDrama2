package io.adjoe.core.net;

import androidx.annotation.Nullable;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import p139il1Li.L111;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class x extends Exception {
    public final int a;
    public String b;

    public x(String str, @Nullable String str2, int i) {
        super("Http Error");
        this.a = i;
        this.b = str2;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        StringBuilder sbIL1Iii = L111.IL1Iii("HttpStatusException{code=");
        sbIL1Iii.append(this.a);
        sbIL1Iii.append(", errorBody='");
        sbIL1Iii.append(this.b);
        sbIL1Iii.append('\'');
        sbIL1Iii.append(AbstractJsonLexerKt.END_OBJ);
        sbIL1Iii.append('\'');
        sbIL1Iii.append(super.toString());
        return sbIL1Iii.toString();
    }

    public x(String str, int i) {
        super(str);
        this.a = i;
    }

    public x(Throwable th) {
        super(th);
        this.a = -998;
    }

    public x(String str, Throwable th, int i) {
        super(str, th);
        this.a = i;
    }
}
