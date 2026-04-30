package com.bytedance.adsdk.ugeno.gq;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class gb implements Ofk {
    @Override // com.bytedance.adsdk.ugeno.gq.Ofk
    public List<Czi> gb() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Czi("slide") { // from class: com.bytedance.adsdk.ugeno.gq.gb.1
            @Override // com.bytedance.adsdk.ugeno.gq.Czi
            public com.bytedance.adsdk.ugeno.gq.gq.ax gb(Context context) {
                return new com.bytedance.adsdk.ugeno.gq.gq.jK(context);
            }
        });
        arrayList.add(new Czi("tap") { // from class: com.bytedance.adsdk.ugeno.gq.gb.2
            @Override // com.bytedance.adsdk.ugeno.gq.Czi
            public com.bytedance.adsdk.ugeno.gq.gq.ax gb(Context context) {
                return new com.bytedance.adsdk.ugeno.gq.gq.id(context);
            }
        });
        arrayList.add(new Czi("timer") { // from class: com.bytedance.adsdk.ugeno.gq.gb.3
            @Override // com.bytedance.adsdk.ugeno.gq.Czi
            public com.bytedance.adsdk.ugeno.gq.gq.ax gb(Context context) {
                return new com.bytedance.adsdk.ugeno.gq.gq.LQ(context);
            }
        });
        arrayList.add(new Czi("touchStart") { // from class: com.bytedance.adsdk.ugeno.gq.gb.4
            @Override // com.bytedance.adsdk.ugeno.gq.Czi
            public com.bytedance.adsdk.ugeno.gq.gq.ax gb(Context context) {
                return new com.bytedance.adsdk.ugeno.gq.gq.Rct(context);
            }
        });
        arrayList.add(new Czi("touchEnd") { // from class: com.bytedance.adsdk.ugeno.gq.gb.5
            @Override // com.bytedance.adsdk.ugeno.gq.Czi
            public com.bytedance.adsdk.ugeno.gq.gq.ax gb(Context context) {
                return new com.bytedance.adsdk.ugeno.gq.gq.Is(context);
            }
        });
        arrayList.add(new Czi("animateState") { // from class: com.bytedance.adsdk.ugeno.gq.gb.6
            @Override // com.bytedance.adsdk.ugeno.gq.Czi
            public com.bytedance.adsdk.ugeno.gq.gq.ax gb(Context context) {
                return new com.bytedance.adsdk.ugeno.gq.gq.pFY(context);
            }
        });
        return arrayList;
    }
}
