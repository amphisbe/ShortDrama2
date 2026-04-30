package com.google.gson;

import com.google.gson.internal.Excluder;
import com.google.gson.internal.bind.IL1Iii;
import com.google.gson.internal.bind.TypeAdapters;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.gson.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class IL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public Excluder f27335IL1Iii = Excluder.f27344LLL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public LongSerializationPolicy f27337ILil = LongSerializationPolicy.DEFAULT;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public ILil f27334I1I = FieldNamingPolicy.IDENTITY;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final Map f7623IL = new HashMap();

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final List f27338Ilil = new ArrayList();

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final List f7631lLi1LL = new ArrayList();

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public boolean f7627iILLL1 = false;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public String f7624IiL = I1I.f76081;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public int f7626L11I = 2;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public int f7632il = 2;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public boolean f27336ILL = false;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public boolean f7625Ll1 = false;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public boolean f7628lIiI = true;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public boolean f7622ILl = false;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public boolean f27339Lil = false;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public boolean f27340LlLI1 = false;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public boolean f7630llL1ii = true;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public InterfaceC2072ILl f7629lIlii = I1I.f7607lIII;

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public InterfaceC2072ILl f27341iIi1 = I1I.f27315LL1IL;

    /* JADX INFO: renamed from: iIlLiL, reason: collision with root package name */
    public final LinkedList f27342iIlLiL = new LinkedList();

    public IL I1I() {
        this.f7628lIiI = false;
        return this;
    }

    public IL Ilil() {
        this.f7627iILLL1 = true;
        return this;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public IL m6872lLi1LL() {
        this.f7622ILl = true;
        return this;
    }

    public final void IL1Iii(String str, int i, int i2, List list) {
        LlLI1 llLI1ILil;
        LlLI1 llLI1ILil2;
        boolean z = com.google.gson.internal.sql.IL1Iii.f27444IL1Iii;
        LlLI1 llLI1IL1Iii = null;
        if (str != null && !str.trim().isEmpty()) {
            llLI1ILil = IL1Iii.ILil.f27385ILil.ILil(str);
            if (z) {
                llLI1IL1Iii = com.google.gson.internal.sql.IL1Iii.f27443I1I.ILil(str);
                llLI1ILil2 = com.google.gson.internal.sql.IL1Iii.f27445ILil.ILil(str);
            } else {
                llLI1ILil2 = null;
            }
        } else {
            if (i == 2 || i2 == 2) {
                return;
            }
            LlLI1 llLI1IL1Iii2 = IL1Iii.ILil.f27385ILil.IL1Iii(i, i2);
            if (z) {
                llLI1IL1Iii = com.google.gson.internal.sql.IL1Iii.f27443I1I.IL1Iii(i, i2);
                LlLI1 llLI1IL1Iii3 = com.google.gson.internal.sql.IL1Iii.f27445ILil.IL1Iii(i, i2);
                llLI1ILil = llLI1IL1Iii2;
                llLI1ILil2 = llLI1IL1Iii3;
            } else {
                llLI1ILil = llLI1IL1Iii2;
                llLI1ILil2 = null;
            }
        }
        list.add(llLI1ILil);
        if (z) {
            list.add(llLI1IL1Iii);
            list.add(llLI1ILil2);
        }
    }

    public I1I ILil() {
        ArrayList arrayList = new ArrayList(this.f27338Ilil.size() + this.f7631lLi1LL.size() + 3);
        arrayList.addAll(this.f27338Ilil);
        Collections.reverse(arrayList);
        ArrayList arrayList2 = new ArrayList(this.f7631lLi1LL);
        Collections.reverse(arrayList2);
        arrayList.addAll(arrayList2);
        IL1Iii(this.f7624IiL, this.f7626L11I, this.f7632il, arrayList);
        return new I1I(this.f27335IL1Iii, this.f27334I1I, new HashMap(this.f7623IL), this.f7627iILLL1, this.f27336ILL, this.f27339Lil, this.f7628lIiI, this.f7622ILl, this.f27340LlLI1, this.f7625Ll1, this.f7630llL1ii, this.f27337ILil, this.f7624IiL, this.f7626L11I, this.f7632il, new ArrayList(this.f27338Ilil), new ArrayList(this.f7631lLi1LL), arrayList, this.f7629lIlii, this.f27341iIi1, new ArrayList(this.f27342iIlLiL));
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public IL m6871IL(Type type, Object obj) {
        Objects.requireNonNull(type);
        com.google.gson.internal.IL1Iii.IL1Iii(obj instanceof Lil);
        if (obj instanceof Lil) {
            this.f27338Ilil.add(TypeAdapters.IL1Iii(iiLIL.IL1Iii.get(type), (Lil) obj));
        }
        return this;
    }
}
