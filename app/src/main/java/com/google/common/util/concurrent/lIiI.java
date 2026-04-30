package com.google.common.util.concurrent;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.google.common.util.concurrent.lIi丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class lIiI extends Ll1 implements lL {

    /* JADX INFO: renamed from: com.google.common.util.concurrent.lIi丨I$IL1Iii */
    public static abstract class IL1Iii extends lIiI {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final lL f7186ill;

        @Override // com.google.common.collect.AbstractC2015iLl
        /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public final lL delegate() {
            return this.f7186ill;
        }

        public IL1Iii(lL lLVar) {
            this.f7186ill = (lL) p016IiL.LlLI1.m416llL1ii(lLVar);
        }
    }

    /* JADX INFO: renamed from: ILil */
    public abstract lL IL1Iii();

    @Override // com.google.common.util.concurrent.lL
    public void addListener(Runnable runnable, Executor executor) {
        IL1Iii().addListener(runnable, executor);
    }
}
