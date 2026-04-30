package com.google.gson.internal.bind;

import com.google.gson.InterfaceC2072ILl;
import com.google.gson.Lil;
import com.google.gson.LlLI1;
import com.google.gson.ToNumberPolicy;
import com.google.gson.internal.LinkedTreeMap;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class ObjectTypeAdapter extends Lil {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final LlLI1 f27396I1I = m6923lLi1LL(ToNumberPolicy.DOUBLE);

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final com.google.gson.I1I f27397IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final InterfaceC2072ILl f27398ILil;

    public static /* synthetic */ class IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final /* synthetic */ int[] f27399IL1Iii;

        static {
            int[] iArr = new int[JsonToken.values().length];
            f27399IL1Iii = iArr;
            try {
                iArr[JsonToken.BEGIN_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f27399IL1Iii[JsonToken.BEGIN_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f27399IL1Iii[JsonToken.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f27399IL1Iii[JsonToken.NUMBER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f27399IL1Iii[JsonToken.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f27399IL1Iii[JsonToken.NULL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public ObjectTypeAdapter(com.google.gson.I1I i1i, InterfaceC2072ILl interfaceC2072ILl) {
        this.f27397IL1Iii = i1i;
        this.f27398ILil = interfaceC2072ILl;
    }

    public static LlLI1 Ilil(InterfaceC2072ILl interfaceC2072ILl) {
        return interfaceC2072ILl == ToNumberPolicy.DOUBLE ? f27396I1I : m6923lLi1LL(interfaceC2072ILl);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    private static LlLI1 m6923lLi1LL(final InterfaceC2072ILl interfaceC2072ILl) {
        return new LlLI1() { // from class: com.google.gson.internal.bind.ObjectTypeAdapter.1
            @Override // com.google.gson.LlLI1
            public Lil IL1Iii(com.google.gson.I1I i1i, iiLIL.IL1Iii iL1Iii) {
                if (iL1Iii.getRawType() != Object.class) {
                    return null;
                }
                return new ObjectTypeAdapter(i1i, interfaceC2072ILl);
            }
        };
    }

    @Override // com.google.gson.Lil
    /* JADX INFO: renamed from: I丨L */
    public void mo4432IL(p028IILLI.ILil iLil, Object obj) throws IOException {
        if (obj == null) {
            iLil.iIi1();
            return;
        }
        Lil Lil2 = this.f27397IL1Iii.Lil(obj.getClass());
        if (!(Lil2 instanceof ObjectTypeAdapter)) {
            Lil2.mo4432IL(iLil, obj);
        } else {
            iLil.Ilil();
            iLil.mo1136IiL();
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final Object m6924IiL(p028IILLI.IL1Iii iL1Iii, JsonToken jsonToken) throws IOException {
        int i = IL1Iii.f27399IL1Iii[jsonToken.ordinal()];
        if (i == 1) {
            iL1Iii.ILil();
            return new ArrayList();
        }
        if (i != 2) {
            return null;
        }
        iL1Iii.I1I();
        return new LinkedTreeMap();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final Object m6925iILLL1(p028IILLI.IL1Iii iL1Iii, JsonToken jsonToken) {
        int i = IL1Iii.f27399IL1Iii[jsonToken.ordinal()];
        if (i == 3) {
            return iL1Iii.mo1130LLlI1();
        }
        if (i == 4) {
            return this.f27398ILil.readNumber(iL1Iii);
        }
        if (i == 5) {
            return Boolean.valueOf(iL1Iii.iIlLiL());
        }
        if (i == 6) {
            iL1Iii.LL1IL();
            return null;
        }
        throw new IllegalStateException("Unexpected token: " + jsonToken);
    }

    @Override // com.google.gson.Lil
    public Object ILil(p028IILLI.IL1Iii iL1Iii) throws IOException {
        String strMo1121LlLLL;
        boolean z;
        JsonToken jsonTokenLlI = iL1Iii.llI();
        Object objM6924IiL = m6924IiL(iL1Iii, jsonTokenLlI);
        if (objM6924IiL == null) {
            return m6925iILLL1(iL1Iii, jsonTokenLlI);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            if (iL1Iii.Lil()) {
                if (objM6924IiL instanceof Map) {
                    strMo1121LlLLL = iL1Iii.mo1121LlLLL();
                } else {
                    strMo1121LlLLL = null;
                }
                JsonToken jsonTokenLlI2 = iL1Iii.llI();
                Object objM6924IiL2 = m6924IiL(iL1Iii, jsonTokenLlI2);
                if (objM6924IiL2 != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (objM6924IiL2 == null) {
                    objM6924IiL2 = m6925iILLL1(iL1Iii, jsonTokenLlI2);
                }
                if (objM6924IiL instanceof List) {
                    ((List) objM6924IiL).add(objM6924IiL2);
                } else {
                    ((Map) objM6924IiL).put(strMo1121LlLLL, objM6924IiL2);
                }
                if (z) {
                    arrayDeque.addLast(objM6924IiL);
                    objM6924IiL = objM6924IiL2;
                }
            } else {
                if (objM6924IiL instanceof List) {
                    iL1Iii.mo1122iILLL1();
                } else {
                    iL1Iii.mo1115IiL();
                }
                if (arrayDeque.isEmpty()) {
                    return objM6924IiL;
                }
                objM6924IiL = arrayDeque.removeLast();
            }
        }
    }
}
