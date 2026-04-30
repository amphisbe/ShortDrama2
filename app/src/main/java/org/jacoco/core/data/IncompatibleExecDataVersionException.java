package org.jacoco.core.data;

import java.io.IOException;
import p137ii.IL1Iii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class IncompatibleExecDataVersionException extends IOException {
    private static final long serialVersionUID = 1;
    private final int actualVersion;

    public int getActualVersion() {
        return this.actualVersion;
    }

    public int getExpectedVersion() {
        return IL1Iii.f30756IL1Iii;
    }

    public IncompatibleExecDataVersionException(int i) {
        super(String.format("Cannot read execution data version 0x%x. This version of JaCoCo uses execution data version 0x%x.", Integer.valueOf(i), Integer.valueOf(IL1Iii.f30756IL1Iii)));
        this.actualVersion = i;
    }
}
