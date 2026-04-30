package com.google.gson.internal.bind;

import com.google.gson.IiL;
import com.google.gson.JsonSyntaxException;
import com.google.gson.Lil;
import com.google.gson.Ll1;
import com.google.gson.LlLI1;
import com.google.gson.internal.ILL;
import com.google.gson.internal.iILLL1;
import com.google.gson.internal.lLi1LL;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public final class MapTypeAdapterFactory implements LlLI1 {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final com.google.gson.internal.I1I f7678ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final boolean f7679;

    public final class IL1Iii extends Lil {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final iILLL1 f27390I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Lil f27391IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final Lil f27392ILil;

        public IL1Iii(com.google.gson.I1I i1i, Type type, Lil lil, Type type2, Lil lil2, iILLL1 iilll1) {
            this.f27391IL1Iii = new lLi1LL(i1i, lil, type);
            this.f27392ILil = new lLi1LL(i1i, lil2, type2);
            this.f27390I1I = iilll1;
        }

        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo4432IL(p028IILLI.ILil iLil, Map map) throws IOException {
            if (map == null) {
                iLil.iIi1();
                return;
            }
            if (!MapTypeAdapterFactory.this.f7679) {
                iLil.Ilil();
                for (Map.Entry entry : map.entrySet()) {
                    iLil.LlLI1(String.valueOf(entry.getKey()));
                    this.f27392ILil.mo4432IL(iLil, entry.getValue());
                }
                iLil.mo1136IiL();
                return;
            }
            ArrayList arrayList = new ArrayList(map.size());
            ArrayList arrayList2 = new ArrayList(map.size());
            int i = 0;
            boolean z = false;
            for (Map.Entry entry2 : map.entrySet()) {
                IiL iiLI1I = this.f27391IL1Iii.I1I(entry2.getKey());
                arrayList.add(iiLI1I);
                arrayList2.add(entry2.getValue());
                z |= iiLI1I.m6873IL() || iiLI1I.m6875lLi1LL();
            }
            if (!z) {
                iLil.Ilil();
                int size = arrayList.size();
                while (i < size) {
                    iLil.LlLI1(Ilil((IiL) arrayList.get(i)));
                    this.f27392ILil.mo4432IL(iLil, arrayList2.get(i));
                    i++;
                }
                iLil.mo1136IiL();
                return;
            }
            iLil.mo1135IL();
            int size2 = arrayList.size();
            while (i < size2) {
                iLil.mo1135IL();
                ILL.ILil((IiL) arrayList.get(i), iLil);
                this.f27392ILil.mo4432IL(iLil, arrayList2.get(i));
                iLil.mo1142iILLL1();
                i++;
            }
            iLil.mo1142iILLL1();
        }

        public final String Ilil(IiL iiL) {
            if (iiL.m6874iILLL1()) {
                Ll1 ll1I1I = iiL.I1I();
                if (ll1I1I.LlLI1()) {
                    return String.valueOf(ll1I1I.m6878Ll1());
                }
                if (ll1I1I.m6876ILl()) {
                    return Boolean.toString(ll1I1I.m6877IiL());
                }
                if (ll1I1I.m6881llL1ii()) {
                    return ll1I1I.m6880lIiI();
                }
                throw new AssertionError();
            }
            if (iiL.Ilil()) {
                return AbstractJsonLexerKt.NULL;
            }
            throw new AssertionError();
        }

        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Map ILil(p028IILLI.IL1Iii iL1Iii) throws IOException {
            JsonToken jsonTokenLlI = iL1Iii.llI();
            if (jsonTokenLlI == JsonToken.NULL) {
                iL1Iii.LL1IL();
                return null;
            }
            Map map = (Map) this.f27390I1I.construct();
            if (jsonTokenLlI == JsonToken.BEGIN_ARRAY) {
                iL1Iii.ILil();
                while (iL1Iii.Lil()) {
                    iL1Iii.ILil();
                    Object objILil = this.f27391IL1Iii.ILil(iL1Iii);
                    if (map.put(objILil, this.f27392ILil.ILil(iL1Iii)) == null) {
                        iL1Iii.mo1122iILLL1();
                    } else {
                        throw new JsonSyntaxException("duplicate key: " + objILil);
                    }
                }
                iL1Iii.mo1122iILLL1();
                return map;
            }
            iL1Iii.I1I();
            while (iL1Iii.Lil()) {
                lLi1LL.f27442IL1Iii.IL1Iii(iL1Iii);
                Object objILil2 = this.f27391IL1Iii.ILil(iL1Iii);
                if (map.put(objILil2, this.f27392ILil.ILil(iL1Iii)) != null) {
                    throw new JsonSyntaxException("duplicate key: " + objILil2);
                }
            }
            iL1Iii.mo1115IiL();
            return map;
        }
    }

    public final Lil ILil(com.google.gson.I1I i1i, Type type) {
        return (type == Boolean.TYPE || type == Boolean.class) ? TypeAdapters.f7726lLi1LL : i1i.m6851ILl(iiLIL.IL1Iii.get(type));
    }

    public MapTypeAdapterFactory(com.google.gson.internal.I1I i1i, boolean z) {
        this.f7678ill = i1i;
        this.f7679 = z;
    }

    @Override // com.google.gson.LlLI1
    public Lil IL1Iii(com.google.gson.I1I i1i, iiLIL.IL1Iii iL1Iii) {
        Type type = iL1Iii.getType();
        Class rawType = iL1Iii.getRawType();
        if (!Map.class.isAssignableFrom(rawType)) {
            return null;
        }
        Type[] typeArrM6901il = com.google.gson.internal.ILil.m6901il(type, rawType);
        return new IL1Iii(i1i, typeArrM6901il[0], ILil(i1i, typeArrM6901il[0]), typeArrM6901il[1], i1i.m6851ILl(iiLIL.IL1Iii.get(typeArrM6901il[1])), this.f7678ill.ILil(iL1Iii));
    }
}
