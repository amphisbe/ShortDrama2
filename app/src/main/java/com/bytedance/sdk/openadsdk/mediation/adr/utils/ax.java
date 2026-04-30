package com.bytedance.sdk.openadsdk.mediation.adr.utils;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class ax {
    public static final ExecutorService gb = Executors.newFixedThreadPool(4);
    public static final ExecutorService pFY = Executors.newFixedThreadPool(2);
    public static final ScheduledExecutorService ax = Executors.newSingleThreadScheduledExecutor();
}
