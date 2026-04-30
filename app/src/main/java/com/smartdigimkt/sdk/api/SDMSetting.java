package com.smartdigimkt.sdk.api;

import android.content.Context;
import android.location.Location;
import com.smartdigimkt.m6.b;
import com.smartdigimkt.m6.c;
import com.smartdigimkt.s6.d;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class SDMSetting {
    public void setDelayInspectTime(long j) {
        if (j < 0) {
            return;
        }
        c.a(j);
    }

    public void setGDPRUploadDataLevel(Context context, int i) {
        if (context == null) {
            return;
        }
        if (i == 0 || i == 1) {
            d.a(context).a(i);
        }
    }

    public void setInspectInterval(long j) {
        if (j < 0) {
            return;
        }
        c.b(j);
    }

    public void deniedUploadDeviceInfo(String... strArr) {
        b.p().b(strArr);
    }

    public void setDebug(boolean z) {
        b.p().e(z);
    }

    public void setEnableGetDeviceInfoInBg(boolean z) {
        c.a(z);
    }

    public void setEnableGetRunningAppProcesses(boolean z) {
        c.b(z);
    }

    public void setExcludePkgList(List<String> list) {
        b.p().a(list);
    }

    public void setLocation(Location location) {
        c.a(location);
    }

    public void setPersonalizedAdStatus(int i) {
        c.a(i);
    }

    public void setTagForChildDirectedTreatment(boolean z) {
        b.p().a(z);
    }

    public void setUserDeviceInfo(SDMUserDeviceInfo sDMUserDeviceInfo) {
        c.a(sDMUserDeviceInfo);
    }

    public void setWxAppId(String str) {
        b.p().h(str);
    }

    public void setWxInstallStatus(boolean z) {
        c.c(z);
    }

    public void undeniedUploadDeviceInfo(String... strArr) {
        b.p().a(strArr);
    }
}
