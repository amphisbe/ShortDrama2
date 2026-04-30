package com.bykv.vk.openvk.gb.gb.pFY.gb.pFY;

import android.content.Context;
import com.bykv.vk.openvk.gb.gb.gb.jK.gb;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class ax {
    public static final ConcurrentHashMap<String, pFY> gb = new ConcurrentHashMap<>();

    public static synchronized void gb(Context context, com.bykv.vk.openvk.gb.gb.gb.ax.ax axVar, gb.InterfaceC0186gb interfaceC0186gb) {
        if (axVar == null) {
            return;
        }
        try {
            ConcurrentHashMap<String, pFY> concurrentHashMap = gb;
            pFY pfy = concurrentHashMap.get(axVar.ZMn());
            if (pfy == null) {
                pfy = new pFY(context, axVar);
                concurrentHashMap.put(axVar.ZMn(), pfy);
                axVar.cHk();
                axVar.ZMn();
            }
            pfy.gb(interfaceC0186gb);
            axVar.cHk();
            axVar.ZMn();
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized void gb(com.bykv.vk.openvk.gb.gb.gb.ax.ax axVar) {
        try {
            pFY pfyRemove = gb.remove(axVar.ZMn());
            if (pfyRemove != null) {
                pfyRemove.gb(true);
            }
            axVar.cHk();
            axVar.ZMn();
        } catch (Throwable th) {
            throw th;
        }
    }
}
