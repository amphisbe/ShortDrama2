package com.google.common.collect;

/* JADX INFO: renamed from: com.google.common.collect.丨丨l丨1L, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class C2048l1L extends ImmutableListMultimap {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public static final C2048l1L f7108ill = new C2048l1L();
    private static final long serialVersionUID = 0;

    private Object readResolve() {
        return f7108ill;
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.L11I, com.google.common.collect.Li1iLi
    public ImmutableMap asMap() {
        return super.asMap();
    }

    public C2048l1L() {
        super(ImmutableMap.of(), 0);
    }
}
