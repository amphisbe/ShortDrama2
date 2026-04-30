package com.google.gson.internal.bind;

import com.google.gson.InterfaceC2072ILl;
import com.google.gson.JsonSyntaxException;
import com.google.gson.Lil;
import com.google.gson.LlLI1;
import com.google.gson.ToNumberPolicy;
import com.google.gson.stream.JsonToken;
import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class NumberTypeAdapter extends Lil {

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final LlLI1 f27393ILil = m6920lLi1LL(ToNumberPolicy.LAZILY_PARSED_NUMBER);

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final InterfaceC2072ILl f27394IL1Iii;

    public static /* synthetic */ class IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final /* synthetic */ int[] f27395IL1Iii;

        static {
            int[] iArr = new int[JsonToken.values().length];
            f27395IL1Iii = iArr;
            try {
                iArr[JsonToken.NULL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f27395IL1Iii[JsonToken.NUMBER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f27395IL1Iii[JsonToken.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static LlLI1 Ilil(InterfaceC2072ILl interfaceC2072ILl) {
        return interfaceC2072ILl == ToNumberPolicy.LAZILY_PARSED_NUMBER ? f27393ILil : m6920lLi1LL(interfaceC2072ILl);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static LlLI1 m6920lLi1LL(InterfaceC2072ILl interfaceC2072ILl) {
        return new LlLI1() { // from class: com.google.gson.internal.bind.NumberTypeAdapter.1
            @Override // com.google.gson.LlLI1
            public Lil IL1Iii(com.google.gson.I1I i1i, iiLIL.IL1Iii iL1Iii) {
                if (iL1Iii.getRawType() == Number.class) {
                    return NumberTypeAdapter.this;
                }
                return null;
            }
        };
    }

    public NumberTypeAdapter(InterfaceC2072ILl interfaceC2072ILl) {
        this.f27394IL1Iii = interfaceC2072ILl;
    }

    @Override // com.google.gson.Lil
    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void mo4432IL(p028IILLI.ILil iLil, Number number) throws IOException {
        iLil.mo1134IIi(number);
    }

    @Override // com.google.gson.Lil
    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Number ILil(p028IILLI.IL1Iii iL1Iii) throws IOException {
        JsonToken jsonTokenLlI = iL1Iii.llI();
        int i = IL1Iii.f27395IL1Iii[jsonTokenLlI.ordinal()];
        if (i != 1) {
            if (i != 2 && i != 3) {
                throw new JsonSyntaxException("Expecting number, got: " + jsonTokenLlI + "; at path " + iL1Iii.getPath());
            }
            return this.f27394IL1Iii.readNumber(iL1Iii);
        }
        iL1Iii.LL1IL();
        return null;
    }
}
