package com.smartdigimkt.z2;

import android.app.Activity;
import com.smartdigimkt.expressad.video.bt.module.AnythinkBTContainer;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class i extends b {
    private Activity Y;
    private AnythinkBTContainer Z;

    public i(Activity activity, AnythinkBTContainer anythinkBTContainer) {
        this.Y = activity;
        this.Z = anythinkBTContainer;
    }

    @Override // com.smartdigimkt.z2.b, com.smartdigimkt.x2.d
    public void click(int i, String str) {
        super.click(i, str);
        AnythinkBTContainer anythinkBTContainer = this.Z;
        if (anythinkBTContainer != null) {
            anythinkBTContainer.click(i, str);
        }
    }

    @Override // com.smartdigimkt.z2.b, com.smartdigimkt.x2.d
    public void handlerH5Exception(int i, String str) {
        super.handlerH5Exception(i, str);
        AnythinkBTContainer anythinkBTContainer = this.Z;
        if (anythinkBTContainer != null) {
            anythinkBTContainer.handlerH5Exception(i, str);
        }
    }

    @Override // com.smartdigimkt.z2.b, com.smartdigimkt.x2.b
    public void reactDeveloper(Object obj, String str) {
        super.reactDeveloper(obj, str);
        AnythinkBTContainer anythinkBTContainer = this.Z;
        if (anythinkBTContainer != null) {
            anythinkBTContainer.reactDeveloper(obj, str);
        }
    }

    @Override // com.smartdigimkt.z2.b, com.smartdigimkt.x2.b
    public void reportUrls(Object obj, String str) {
        super.reportUrls(obj, str);
        AnythinkBTContainer anythinkBTContainer = this.Z;
        if (anythinkBTContainer != null) {
            anythinkBTContainer.reportUrls(obj, str);
        } else {
            com.smartdigimkt.z1.c.c().c(obj, str);
        }
    }
}
