package com.google.android.exoplayer2.text.ssa;

import android.text.TextUtils;
import com.google.android.exoplayer2.util.Assertions;
import p016IiL.I1I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class IL1Iii {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final int f26173I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final int f26174IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final int f26175ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final int f26176Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final int f5943IL;

    public static IL1Iii IL1Iii(String str) {
        Assertions.checkArgument(str.startsWith("Format:"));
        String[] strArrSplit = TextUtils.split(str.substring(7), ",");
        int i = -1;
        int i2 = -1;
        int i3 = -1;
        int i4 = -1;
        for (int i5 = 0; i5 < strArrSplit.length; i5++) {
            String strIlil = I1I.Ilil(strArrSplit[i5].trim());
            strIlil.getClass();
            switch (strIlil) {
                case "end":
                    i2 = i5;
                    break;
                case "text":
                    i4 = i5;
                    break;
                case "start":
                    i = i5;
                    break;
                case "style":
                    i3 = i5;
                    break;
            }
        }
        if (i == -1 || i2 == -1 || i4 == -1) {
            return null;
        }
        return new IL1Iii(i, i2, i3, i4, strArrSplit.length);
    }

    public IL1Iii(int i, int i2, int i3, int i4, int i5) {
        this.f26174IL1Iii = i;
        this.f26175ILil = i2;
        this.f26173I1I = i3;
        this.f5943IL = i4;
        this.f26176Ilil = i5;
    }
}
