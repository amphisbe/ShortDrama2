package iLiIi;

import io.adjoe.protection.core.m;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class I11L {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final m f30085I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final int f30086IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f30087ILil;

    public final boolean I1I() {
        int i = this.f30086IL1Iii;
        return i >= 200 && i < 300;
    }

    public final m IL1Iii() {
        return this.f30085I1I;
    }

    public final String ILil() {
        return this.f30087ILil;
    }

    public final String toString() {
        return "Result{code=" + this.f30086IL1Iii + ", response='" + this.f30087ILil + "', errorResponse=" + this.f30085I1I + ", headers=" + ((Object) null) + AbstractJsonLexerKt.END_OBJ;
    }

    public I11L(int i, String str, m mVar) {
        this.f30086IL1Iii = i;
        this.f30087ILil = str;
        this.f30085I1I = mVar;
    }
}
