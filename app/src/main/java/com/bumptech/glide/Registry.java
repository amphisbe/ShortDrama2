package com.bumptech.glide;

import androidx.annotation.NonNull;
import androidx.core.util.Pools;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.iILLL1;
import com.bumptech.glide.load.data.lLi1LL;
import iI.AbstractC3352il;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p010ILLIi.IL;
import p010ILLIi.lLi1LL;
import p049LIll.Lil;
import p049LIll.LlLI1;
import p049LIll.llL1ii;
import p143l1IIi1.C3647il;
import p143l1IIi1.iIlLiL;
import p143l1IIi1.lL;
import p266.IiL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class Registry {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final lLi1LL f24873I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final llL1ii f24874IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final p010ILLIi.IL1Iii f24875ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final iILLL1 f24876Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final p010ILLIi.iILLL1 f4512IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final IL f4513IiL = new IL();

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final p010ILLIi.I1I f4514L11I = new p010ILLIi.I1I();

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final p010ILLIi.ILil f4515iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final p090iI1iI.iILLL1 f4516lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final Pools.Pool f4517il;

    public static final class NoImageHeaderParserException extends MissingComponentException {
        public NoImageHeaderParserException() {
            super("Failed to find image header parser.");
        }
    }

    public static class NoModelLoaderAvailableException extends MissingComponentException {
        public NoModelLoaderAvailableException(@NonNull Object obj) {
            super("Failed to find any ModelLoaders registered for model class: " + obj.getClass());
        }

        public <M> NoModelLoaderAvailableException(@NonNull M m, @NonNull List<Lil> list) {
            super("Found ModelLoaders for model class: " + list + ", but none that handle this specific model instance: " + m);
        }

        public NoModelLoaderAvailableException(@NonNull Class<?> cls, @NonNull Class<?> cls2) {
            super("Failed to find any ModelLoaders for model: " + cls + " and data: " + cls2);
        }
    }

    public static class NoResultEncoderAvailableException extends MissingComponentException {
        public NoResultEncoderAvailableException(@NonNull Class<?> cls) {
            super("Failed to find result encoder for resource class: " + cls + ", you may need to consider registering a new Encoder for the requested type or DiskCacheStrategy.DATA/DiskCacheStrategy.NONE if caching your transformed resource is unnecessary.");
        }
    }

    public static class NoSourceEncoderAvailableException extends MissingComponentException {
        public NoSourceEncoderAvailableException(@NonNull Class<?> cls) {
            super("Failed to find source encoder for data class: " + cls);
        }
    }

    public static class MissingComponentException extends RuntimeException {
        public MissingComponentException(@NonNull String str) {
            super(str);
        }
    }

    public Registry I1I(Class cls, p266.IL1Iii iL1Iii) {
        this.f24875ILil.IL1Iii(cls, iL1Iii);
        return this;
    }

    public Registry IL1Iii(Class cls, Class cls2, LlLI1 llLI1) {
        this.f24874IL1Iii.IL1Iii(cls, cls2, llLI1);
        return this;
    }

    public IiL ILL(lL lLVar) {
        IiL iiLILil = this.f4512IL.ILil(lLVar.IL1Iii());
        if (iiLILil != null) {
            return iiLILil;
        }
        throw new NoResultEncoderAvailableException(lLVar.IL1Iii());
    }

    public Registry ILil(Class cls, Class cls2, p266.iILLL1 iilll1) {
        Ilil("legacy_append", cls, cls2, iilll1);
        return this;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public boolean m4215ILl(lL lLVar) {
        return this.f4512IL.ILil(lLVar.IL1Iii()) != null;
    }

    public Registry Ilil(String str, Class cls, Class cls2, p266.iILLL1 iilll1) {
        this.f24873I1I.IL1Iii(str, iilll1, cls, cls2);
        return this;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public Registry m4216IL(Class cls, IiL iiL) {
        this.f4512IL.IL1Iii(cls, iiL);
        return this;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public iIlLiL m4217IiL(Class cls, Class cls2, Class cls3) {
        Class cls4;
        Class cls5;
        Class cls6;
        iIlLiL iillilIL1Iii = this.f4514L11I.IL1Iii(cls, cls2, cls3);
        iIlLiL iillil = null;
        if (this.f4514L11I.I1I(iillilIL1Iii)) {
            return null;
        }
        if (iillilIL1Iii != null) {
            return iillilIL1Iii;
        }
        List listM4224lLi1LL = m4224lLi1LL(cls, cls2, cls3);
        if (listM4224lLi1LL.isEmpty()) {
            cls4 = cls;
            cls5 = cls2;
            cls6 = cls3;
        } else {
            cls4 = cls;
            cls5 = cls2;
            cls6 = cls3;
            iillil = new iIlLiL(cls4, cls5, cls6, listM4224lLi1LL, this.f4517il);
        }
        this.f4514L11I.m331IL(cls4, cls5, cls6, iillil);
        return iillil;
    }

    public Registry Lil(ImageHeaderParser imageHeaderParser) {
        this.f4515iILLL1.IL1Iii(imageHeaderParser);
        return this;
    }

    public Registry LlLI1(lLi1LL.IL1Iii iL1Iii) {
        this.f24876Ilil.ILil(iL1Iii);
        return this;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public com.bumptech.glide.load.data.lLi1LL m4218Ll1(Object obj) {
        return this.f24876Ilil.IL1Iii(obj);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public List m4219L11I(Object obj) {
        return this.f24874IL1Iii.m2106IL(obj);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public List m4220iILLL1() {
        List listILil = this.f4515iILLL1.ILil();
        if (listILil.isEmpty()) {
            throw new NoImageHeaderParserException();
        }
        return listILil;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public p266.IL1Iii m4221lIiI(Object obj) {
        p266.IL1Iii iL1IiiILil = this.f24875ILil.ILil(obj.getClass());
        if (iL1IiiILil != null) {
            return iL1IiiILil;
        }
        throw new NoSourceEncoderAvailableException(obj.getClass());
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final Registry m4222lIlii(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.add("legacy_prepend_all");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((String) it.next());
        }
        arrayList.add("legacy_append");
        this.f24873I1I.Ilil(arrayList);
        return this;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public Registry m4223llL1ii(Class cls, Class cls2, p090iI1iI.lLi1LL lli1ll) {
        this.f4516lLi1LL.I1I(cls, cls2, lli1ll);
        return this;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final List m4224lLi1LL(Class cls, Class cls2, Class cls3) {
        ArrayList arrayList = new ArrayList();
        for (Class cls4 : this.f24873I1I.m332IL(cls, cls2)) {
            for (Class cls5 : this.f4516lLi1LL.ILil(cls4, cls3)) {
                arrayList.add(new C3647il(cls, cls4, cls5, this.f24873I1I.ILil(cls, cls4), this.f4516lLi1LL.IL1Iii(cls4, cls5), this.f4517il));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public List m4225il(Class cls, Class cls2, Class cls3) {
        List listIL1Iii = this.f4513IiL.IL1Iii(cls, cls2, cls3);
        if (listIL1Iii == null) {
            listIL1Iii = new ArrayList();
            Iterator it = this.f24874IL1Iii.I1I(cls).iterator();
            while (it.hasNext()) {
                for (Class cls4 : this.f24873I1I.m332IL((Class) it.next(), cls2)) {
                    if (!this.f4516lLi1LL.ILil(cls4, cls3).isEmpty() && !listIL1Iii.contains(cls4)) {
                        listIL1Iii.add(cls4);
                    }
                }
            }
            this.f4513IiL.ILil(cls, cls2, cls3, Collections.unmodifiableList(listIL1Iii));
        }
        return listIL1Iii;
    }

    public Registry() {
        Pools.Pool poolIlil = AbstractC3352il.Ilil();
        this.f4517il = poolIlil;
        this.f24874IL1Iii = new llL1ii(poolIlil);
        this.f24875ILil = new p010ILLIi.IL1Iii();
        this.f24873I1I = new p010ILLIi.lLi1LL();
        this.f4512IL = new p010ILLIi.iILLL1();
        this.f24876Ilil = new iILLL1();
        this.f4516lLi1LL = new p090iI1iI.iILLL1();
        this.f4515iILLL1 = new p010ILLIi.ILil();
        m4222lIlii(Arrays.asList("Animation", "Bitmap", "BitmapDrawable"));
    }
}
