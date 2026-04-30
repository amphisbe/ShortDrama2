package com.airbnb.lottie.model.content;

import com.airbnb.lottie.C1750LLlI1;
import iIi1.iILLL1;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import p014ILl.I1I;
import p075L11I.lIiI;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class MergePaths implements I1I {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final boolean f24622I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f24623IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final MergePathsMode f24624ILil;

    public enum MergePathsMode {
        MERGE,
        ADD,
        SUBTRACT,
        INTERSECT,
        EXCLUDE_INTERSECTIONS;

        public static MergePathsMode forId(int i) {
            return i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? MERGE : EXCLUDE_INTERSECTIONS : INTERSECT : SUBTRACT : ADD : MERGE;
        }
    }

    public String I1I() {
        return this.f24623IL1Iii;
    }

    public MergePathsMode ILil() {
        return this.f24624ILil;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean m3690IL() {
        return this.f24622I1I;
    }

    public String toString() {
        return "MergePaths{mode=" + this.f24624ILil + AbstractJsonLexerKt.END_OBJ;
    }

    public MergePaths(String str, MergePathsMode mergePathsMode, boolean z) {
        this.f24623IL1Iii = str;
        this.f24624ILil = mergePathsMode;
        this.f24622I1I = z;
    }

    @Override // p014ILl.I1I
    public p075L11I.I1I IL1Iii(C1750LLlI1 c1750LLlI1, com.airbnb.lottie.model.layer.IL1Iii iL1Iii) {
        if (!c1750LLlI1.m3812l()) {
            iILLL1.I1I("Animation contains merge paths but they are disabled.");
            return null;
        }
        return new lIiI(this);
    }
}
