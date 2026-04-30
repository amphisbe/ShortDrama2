package com.google.common.collect;

/* JADX INFO: renamed from: com.google.common.collect.LLi丨l, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class LLil extends ImmutableSetMultimap {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public static final LLil f6772ill = new LLil();
    private static final long serialVersionUID = 0;

    private Object readResolve() {
        return f6772ill;
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.L11I, com.google.common.collect.Li1iLi
    public ImmutableMap asMap() {
        return super.asMap();
    }

    public LLil() {
        super(ImmutableMap.of(), 0, null);
    }
}
