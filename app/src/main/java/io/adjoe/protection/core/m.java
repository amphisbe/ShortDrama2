package io.adjoe.protection.core;

import androidx.annotation.Nullable;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class m extends Exception {
    public final int a;
    public String b;

    public m(String str, @Nullable String str2, int i) {
        super("Http Error");
        this.a = i;
        this.b = str2;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return "HttpStatusException{code=" + this.a + ", errorBody='" + this.b + '\'' + AbstractJsonLexerKt.END_OBJ + '\'' + super.toString();
    }

    public m(String str, int i) {
        super(str);
        this.a = i;
    }

    public m(Throwable th) {
        super("HTTP request failed", th);
        this.a = TypedValues.TransitionType.TYPE_TO;
    }
}
