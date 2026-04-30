package com.applovin.impl;

import com.facebook.internal.AnalyticsEvents;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class p1 {
    private final long a;
    private final Object b;
    private String c;
    private String d;

    public Object a() {
        return this.b;
    }

    public long b() {
        return this.a;
    }

    public String c() {
        String str = this.c;
        return str != null ? str : AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN;
    }

    public String d() {
        String str = this.d;
        return str != null ? str : AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN;
    }

    public p1(Object obj, long j) {
        String label;
        this.b = obj;
        this.a = j;
        if (obj instanceof com.applovin.impl.sdk.ad.b) {
            com.applovin.impl.sdk.ad.b bVar = (com.applovin.impl.sdk.ad.b) obj;
            if (bVar.getAdZone().d() != null) {
                label = bVar.getAdZone().d().getLabel();
            } else {
                label = null;
            }
            this.c = label;
            this.d = "AppLovin";
            return;
        }
        if (obj instanceof v2) {
            v2 v2Var = (v2) obj;
            this.c = v2Var.getFormat().getLabel();
            this.d = v2Var.getNetworkName();
        }
    }
}
