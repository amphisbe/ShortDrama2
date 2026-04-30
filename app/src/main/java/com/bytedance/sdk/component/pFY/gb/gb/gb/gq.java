package com.bytedance.sdk.component.pFY.gb.gb.gb;

import android.text.TextUtils;
import com.bytedance.sdk.component.pFY.gb.Is;
import com.bytedance.sdk.component.pFY.gb.Rct;
import com.example.mvvm.utils.MainConstant;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class gq extends Is {
    public cHk Ofk;
    public gb id;

    @Override // com.bytedance.sdk.component.pFY.gb.Is
    public com.bytedance.sdk.component.pFY.gb.gq gb() {
        return this.Ofk;
    }

    @Override // com.bytedance.sdk.component.pFY.gb.Is
    public com.bytedance.sdk.component.pFY.gb.pFY gb(Rct rct) {
        rct.gb(this);
        if (rct.pFY() == null || rct.pFY().gb() == null || TextUtils.isEmpty(rct.pFY().gb().toString())) {
            return null;
        }
        if (gb.gb == null || !gb.gb.pFY() || !this.id.jK() || MainConstant.FILE_NAME_SETTING.equals(rct.cHk())) {
            pFY pfy = new pFY(rct, this.Ofk);
            this.Ofk.ax().add(pfy);
            return pfy;
        }
        pFY pfy2 = new pFY(rct, this.id);
        this.id.ax().add(pfy2);
        return pfy2;
    }

    public gq(Is.gb gbVar) {
        super(gbVar);
        cHk chk = new cHk();
        this.Ofk = chk;
        this.id = new gb(chk.pFY());
    }
}
