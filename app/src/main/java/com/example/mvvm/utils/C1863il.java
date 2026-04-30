package com.example.mvvm.utils;

import com.google.gson.internal.LinkedTreeMap;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.example.mvvm.utils.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class C1863il extends com.google.gson.Lil {
    @Override // com.google.gson.Lil
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void mo4432IL(p028IILLI.ILil iLil, Object obj) {
    }

    /* JADX INFO: renamed from: com.example.mvvm.utils.丨il$IL1Iii */
    public static /* synthetic */ class IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final /* synthetic */ int[] f25049IL1Iii;

        static {
            int[] iArr = new int[JsonToken.values().length];
            f25049IL1Iii = iArr;
            try {
                iArr[JsonToken.BEGIN_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f25049IL1Iii[JsonToken.BEGIN_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f25049IL1Iii[JsonToken.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f25049IL1Iii[JsonToken.NUMBER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f25049IL1Iii[JsonToken.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f25049IL1Iii[JsonToken.NULL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    @Override // com.google.gson.Lil
    public Object ILil(p028IILLI.IL1Iii iL1Iii) throws IOException {
        switch (IL1Iii.f25049IL1Iii[iL1Iii.llI().ordinal()]) {
            case 1:
                ArrayList arrayList = new ArrayList();
                iL1Iii.ILil();
                while (iL1Iii.Lil()) {
                    arrayList.add(ILil(iL1Iii));
                }
                iL1Iii.mo1122iILLL1();
                return arrayList;
            case 2:
                LinkedTreeMap linkedTreeMap = new LinkedTreeMap();
                iL1Iii.I1I();
                while (iL1Iii.Lil()) {
                    linkedTreeMap.put(iL1Iii.mo1121LlLLL(), ILil(iL1Iii));
                }
                iL1Iii.mo1115IiL();
                return linkedTreeMap;
            case 3:
                return iL1Iii.mo1130LLlI1();
            case 4:
                double dI11li1 = iL1Iii.I11li1();
                if (dI11li1 > 9.223372036854776E18d) {
                    return Double.valueOf(dI11li1);
                }
                long j = (long) dI11li1;
                if (dI11li1 == j) {
                    return Long.valueOf(j);
                }
                return Double.valueOf(dI11li1);
            case 5:
                return Boolean.valueOf(iL1Iii.iIlLiL());
            case 6:
                iL1Iii.LL1IL();
                return null;
            default:
                throw new IllegalStateException();
        }
    }
}
