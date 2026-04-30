package com.bytedance.adsdk.gb.pFY.ax.gb;

import java.util.Deque;
import java.util.LinkedList;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class id extends cHk {
    @Override // com.bytedance.adsdk.gb.pFY.ax.gb.cHk
    public int gb(String str, int i, Deque<com.bytedance.adsdk.gb.pFY.pFY.gb> deque, com.bytedance.adsdk.gb.pFY.ax.gb gbVar) {
        com.bytedance.adsdk.gb.pFY.pFY.gb gbVarPollFirst;
        if (')' != gb(i, str)) {
            return gbVar.gb(str, i, deque);
        }
        LinkedList<com.bytedance.adsdk.gb.pFY.pFY.gb> linkedList = new LinkedList();
        while (true) {
            gbVarPollFirst = deque.pollFirst();
            if (gbVarPollFirst == null || gbVarPollFirst.gb() == com.bytedance.adsdk.gb.pFY.gq.pFY.METHOD || gbVarPollFirst.gb() == com.bytedance.adsdk.gb.pFY.gq.gq.LEFT_PAREN) {
                break;
            }
            linkedList.addFirst(gbVarPollFirst);
        }
        if (gbVarPollFirst == null) {
            throw new IllegalArgumentException(str.substring(0, i));
        }
        if (gbVarPollFirst.gb() != com.bytedance.adsdk.gb.pFY.gq.pFY.METHOD) {
            deque.push(com.bytedance.adsdk.gb.pFY.jK.pFY.gb(linkedList, str, i));
            return i + 1;
        }
        com.bytedance.adsdk.gb.pFY.pFY.gb.LQ lq = (com.bytedance.adsdk.gb.pFY.pFY.gb.LQ) gbVarPollFirst;
        LinkedList linkedList2 = new LinkedList();
        LinkedList linkedList3 = new LinkedList();
        for (com.bytedance.adsdk.gb.pFY.pFY.gb gbVar2 : linkedList) {
            if (gbVar2.gb() == com.bytedance.adsdk.gb.pFY.gq.gq.COMMA) {
                linkedList2.add(com.bytedance.adsdk.gb.pFY.jK.pFY.gb(linkedList3, str, i));
                linkedList3.clear();
            } else {
                linkedList3.addLast(gbVar2);
            }
        }
        if (!linkedList3.isEmpty()) {
            linkedList2.add(com.bytedance.adsdk.gb.pFY.jK.pFY.gb(linkedList3, str, i));
        }
        lq.gb((com.bytedance.adsdk.gb.pFY.pFY.gb[]) linkedList2.toArray(new com.bytedance.adsdk.gb.pFY.pFY.gb[linkedList2.size()]));
        int i2 = i + 1;
        deque.push(lq);
        return i2;
    }
}
