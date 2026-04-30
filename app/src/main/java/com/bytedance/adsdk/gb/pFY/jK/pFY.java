package com.bytedance.adsdk.gb.pFY.jK;

import com.bytedance.adsdk.gb.pFY.gq.ax;
import com.bytedance.adsdk.gb.pFY.gq.gq;
import com.bytedance.adsdk.gb.pFY.pFY.gb.BPf;
import com.bytedance.adsdk.gb.pFY.pFY.gb.Db;
import com.bytedance.adsdk.gb.pFY.pFY.gb.Is;
import com.bytedance.adsdk.gb.pFY.pFY.gb.Ofk;
import com.bytedance.adsdk.gb.pFY.pFY.gb.Rct;
import com.bytedance.adsdk.gb.pFY.pFY.gb.ZMn;
import com.bytedance.adsdk.gb.pFY.pFY.gb.cHk;
import com.bytedance.adsdk.gb.pFY.pFY.gb.fw;
import com.bytedance.adsdk.gb.pFY.pFY.gb.id;
import com.bytedance.adsdk.gb.pFY.pFY.gb.jK;
import com.bytedance.adsdk.gb.pFY.pFY.gb.pn;
import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class pFY {
    public static com.bytedance.adsdk.gb.pFY.pFY.gb gb(List<com.bytedance.adsdk.gb.pFY.pFY.gb> list, String str, int i) {
        ax(list, str, i);
        Deque<com.bytedance.adsdk.gb.pFY.pFY.gb> dequeGb = gb(pFY(list, str, i));
        if (dequeGb.size() == 1) {
            return dequeGb.getFirst();
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.gb.pFY.jK.pFY$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] gb;

        static {
            int[] iArr = new int[ax.values().length];
            gb = iArr;
            try {
                iArr[ax.MINUS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                gb[ax.PLUS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                gb[ax.DIVISION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                gb[ax.MULTI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                gb[ax.MOD.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                gb[ax.EQ.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                gb[ax.NOT_EQ.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                gb[ax.GT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                gb[ax.LT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                gb[ax.GT_EQ.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                gb[ax.LT_EQ.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                gb[ax.DOUBLE_AMP.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                gb[ax.DOUBLE_BAR.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    private static Deque<com.bytedance.adsdk.gb.pFY.pFY.gb> pFY(List<com.bytedance.adsdk.gb.pFY.pFY.gb> list, String str, int i) {
        LinkedList<com.bytedance.adsdk.gb.pFY.pFY.gb> linkedList = new LinkedList(list);
        int i2 = 5;
        while (i2 > 0) {
            LinkedList linkedList2 = new LinkedList();
            for (com.bytedance.adsdk.gb.pFY.pFY.gb gbVar : linkedList) {
                if (!linkedList2.isEmpty() && ax.gb(((com.bytedance.adsdk.gb.pFY.pFY.gb) linkedList2.peekLast()).gb()) && ((ax) ((com.bytedance.adsdk.gb.pFY.pFY.gb) linkedList2.peekLast()).gb()).pFY() == i2) {
                    com.bytedance.adsdk.gb.pFY.pFY.gb gbVar2 = (com.bytedance.adsdk.gb.pFY.pFY.gb) linkedList2.pollLast();
                    com.bytedance.adsdk.gb.pFY.pFY.gb gbVar3 = (com.bytedance.adsdk.gb.pFY.pFY.gb) linkedList2.pollLast();
                    if (ax.gb(gbVar3.gb()) || ax.gb(gbVar.gb())) {
                        throw new IllegalArgumentException(str.substring(0, i));
                    }
                    linkedList2.addLast(gb(gbVar3, gbVar2, gbVar));
                } else {
                    linkedList2.addLast(gbVar);
                }
            }
            i2--;
            linkedList = linkedList2;
        }
        return linkedList;
    }

    private static void ax(List<com.bytedance.adsdk.gb.pFY.pFY.gb> list, String str, int i) {
        Iterator<com.bytedance.adsdk.gb.pFY.pFY.gb> it = list.iterator();
        while (it.hasNext()) {
            if (gq.gb(it.next().gb())) {
                throw new IllegalArgumentException(str.substring(0, i));
            }
        }
    }

    private static Deque<com.bytedance.adsdk.gb.pFY.pFY.gb> gb(Deque<com.bytedance.adsdk.gb.pFY.pFY.gb> deque) {
        LinkedList linkedList = new LinkedList();
        for (com.bytedance.adsdk.gb.pFY.pFY.gb gbVar : deque) {
            if (!linkedList.isEmpty() && ((com.bytedance.adsdk.gb.pFY.pFY.gb) linkedList.peekLast()).gb() == ax.COLON) {
                linkedList.pollLast();
                com.bytedance.adsdk.gb.pFY.pFY.gb gbVar2 = (com.bytedance.adsdk.gb.pFY.pFY.gb) linkedList.pollLast();
                if (((com.bytedance.adsdk.gb.pFY.pFY.gb) linkedList.pollLast()).gb() == ax.QUESTION) {
                    com.bytedance.adsdk.gb.pFY.pFY.gb gbVar3 = (com.bytedance.adsdk.gb.pFY.pFY.gb) linkedList.pollLast();
                    BPf bPf = new BPf();
                    bPf.gb(gbVar3);
                    bPf.pFY(gbVar2);
                    bPf.ax(gbVar);
                    linkedList.addLast(bPf);
                } else {
                    throw new IllegalStateException();
                }
            } else {
                linkedList.addLast(gbVar);
            }
        }
        return linkedList;
    }

    private static com.bytedance.adsdk.gb.pFY.pFY.gb gb(com.bytedance.adsdk.gb.pFY.pFY.gb gbVar, com.bytedance.adsdk.gb.pFY.pFY.gb gbVar2, com.bytedance.adsdk.gb.pFY.pFY.gb gbVar3) {
        ZMn is;
        switch (AnonymousClass1.gb[((ax) gbVar2.gb()).ordinal()]) {
            case 1:
                is = new Is();
                break;
            case 2:
                is = new fw();
                break;
            case 3:
                is = new com.bytedance.adsdk.gb.pFY.pFY.gb.gb();
                break;
            case 4:
                is = new Db();
                break;
            case 5:
                is = new Rct();
                break;
            case 6:
                is = new com.bytedance.adsdk.gb.pFY.pFY.gb.gq();
                break;
            case 7:
                is = new pn();
                break;
            case 8:
                is = new cHk();
                break;
            case 9:
                is = new id();
                break;
            case 10:
                is = new jK();
                break;
            case 11:
                is = new Ofk();
                break;
            case 12:
                is = new com.bytedance.adsdk.gb.pFY.pFY.gb.pFY();
                break;
            case 13:
                is = new com.bytedance.adsdk.gb.pFY.pFY.gb.ax();
                break;
            default:
                throw new UnsupportedOperationException(gbVar2.gb().toString());
        }
        is.gb(gbVar);
        is.pFY(gbVar3);
        return is;
    }

    public static boolean gb(Object obj) {
        if (obj == null) {
            return false;
        }
        if (!(obj instanceof Boolean) || ((Boolean) obj).booleanValue()) {
            return !(obj instanceof Number) || ((Number) obj).floatValue() >= 0.0f;
        }
        return false;
    }
}
