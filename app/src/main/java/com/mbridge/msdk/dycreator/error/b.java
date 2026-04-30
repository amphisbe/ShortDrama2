package com.mbridge.msdk.dycreator.error;

import com.smartdigimkt.a6.d;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public enum b {
    NOT_FOUND_VIEWOPTION(d.n, "ViewOption is null"),
    NOT_FOUND_CONTEXT(-102, com.smartdigimkt.d0.b.a),
    FILE_CREATE_VIEW_FILE(-103, "file create view is null"),
    CAMPAIGNEX_IS_NULL(-104, "Campaign size only one"),
    NOT_FOUND_CAMPAIGN(-105, "campaign is null"),
    NOT_FOUND_DYNAMIC_FILE(-106, "dynamic file is not exits"),
    BIND_DATA_FILE_OR_DIR(-107, "data file or file dir is not exits "),
    NOT_FOUND_DYNAMIC_OPTION(-108, "dynamic_option is not exits");

    private int a;
    private String b;

    public int a() {
        return this.a;
    }

    public String b() {
        return this.b;
    }

    b(int i, String str) {
        this.a = i;
        this.b = str;
    }
}
