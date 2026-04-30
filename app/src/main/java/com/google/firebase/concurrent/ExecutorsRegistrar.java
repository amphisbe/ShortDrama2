package com.google.firebase.concurrent;

import I1LilL.L11I;
import I1LilL.LL1IL;
import I1LilL.lL;
import I1LilL.lLi1LL;
import Ilii.I1I;
import Li1iLi.ILil;
import Li1iLi.LlLI1;
import android.os.Build;
import android.os.StrictMode;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.concurrent.UiExecutor;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import p062Lii1ii.IL;
import p062Lii1ii.IL1Iii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class ExecutorsRegistrar implements ComponentRegistrar {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final lL f26809IL1Iii = new lL(new I1I() { // from class: Li1iLi.iIi1
        @Override // Ilii.I1I
        public final Object get() {
            return ExecutorsRegistrar.m6534lIiI(Executors.newFixedThreadPool(4, ExecutorsRegistrar.ILL("Firebase Background", 10, ExecutorsRegistrar.m6532L11I())));
        }
    });

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final lL f26810ILil = new lL(new I1I() { // from class: Li1iLi.iIlLiL
        @Override // Ilii.I1I
        public final Object get() {
            return ExecutorsRegistrar.m6534lIiI(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), ExecutorsRegistrar.ILL("Firebase Lite", 0, ExecutorsRegistrar.m6531Ll1())));
        }
    });

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final lL f26808I1I = new lL(new I1I() { // from class: Li1iLi.I11li1
        @Override // Ilii.I1I
        public final Object get() {
            return ExecutorsRegistrar.m6534lIiI(Executors.newCachedThreadPool(ExecutorsRegistrar.m6536il("Firebase Blocking", 11)));
        }
    });

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final lL f7330IL = new lL(new I1I() { // from class: Li1iLi.丨lL
        @Override // Ilii.I1I
        public final Object get() {
            return Executors.newSingleThreadScheduledExecutor(ExecutorsRegistrar.m6536il("Firebase Scheduler", 0));
        }
    });

    public static /* synthetic */ ScheduledExecutorService IL1Iii(lLi1LL lli1ll) {
        return (ScheduledExecutorService) f26810ILil.get();
    }

    public static ThreadFactory ILL(String str, int i, StrictMode.ThreadPolicy threadPolicy) {
        return new ILil(str, i, threadPolicy);
    }

    public static /* synthetic */ ScheduledExecutorService Ilil(lLi1LL lli1ll) {
        return (ScheduledExecutorService) f26808I1I.get();
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static StrictMode.ThreadPolicy m6531Ll1() {
        return new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build();
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static StrictMode.ThreadPolicy m6532L11I() {
        StrictMode.ThreadPolicy.Builder builderDetectNetwork = new StrictMode.ThreadPolicy.Builder().detectNetwork();
        int i = Build.VERSION.SDK_INT;
        builderDetectNetwork.detectResourceMismatches();
        if (i >= 26) {
            builderDetectNetwork.detectUnbufferedIo();
        }
        return builderDetectNetwork.penaltyLog().build();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static /* synthetic */ ScheduledExecutorService m6533iILLL1(lLi1LL lli1ll) {
        return (ScheduledExecutorService) f26809IL1Iii.get();
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static ScheduledExecutorService m6534lIiI(ExecutorService executorService) {
        return new LlLI1(executorService, (ScheduledExecutorService) f7330IL.get());
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static ThreadFactory m6536il(String str, int i) {
        return new ILil(str, i, null);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List getComponents() {
        return Arrays.asList(I1LilL.I1I.m131IL(LL1IL.IL1Iii(IL1Iii.class, ScheduledExecutorService.class), LL1IL.IL1Iii(IL1Iii.class, ExecutorService.class), LL1IL.IL1Iii(IL1Iii.class, Executor.class)).m146lLi1LL(new L11I() { // from class: Li1iLi.I11L
            @Override // I1LilL.L11I
            public final Object create(lLi1LL lli1ll) {
                return ExecutorsRegistrar.m6533iILLL1(lli1ll);
            }
        }).m142IL(), I1LilL.I1I.m131IL(LL1IL.IL1Iii(p062Lii1ii.ILil.class, ScheduledExecutorService.class), LL1IL.IL1Iii(p062Lii1ii.ILil.class, ExecutorService.class), LL1IL.IL1Iii(p062Lii1ii.ILil.class, Executor.class)).m146lLi1LL(new L11I() { // from class: Li1iLi.llliI
            @Override // I1LilL.L11I
            public final Object create(lLi1LL lli1ll) {
                return ExecutorsRegistrar.Ilil(lli1ll);
            }
        }).m142IL(), I1LilL.I1I.m131IL(LL1IL.IL1Iii(p062Lii1ii.I1I.class, ScheduledExecutorService.class), LL1IL.IL1Iii(p062Lii1ii.I1I.class, ExecutorService.class), LL1IL.IL1Iii(p062Lii1ii.I1I.class, Executor.class)).m146lLi1LL(new L11I() { // from class: Li1iLi.丨l丨
            @Override // I1LilL.L11I
            public final Object create(lLi1LL lli1ll) {
                return ExecutorsRegistrar.IL1Iii(lli1ll);
            }
        }).m142IL(), I1LilL.I1I.I1I(LL1IL.IL1Iii(IL.class, Executor.class)).m146lLi1LL(new L11I() { // from class: Li1iLi.丨丨丨1丨
            @Override // I1LilL.L11I
            public final Object create(lLi1LL lli1ll) {
                return UiExecutor.INSTANCE;
            }
        }).m142IL());
    }
}
