package com.bytedance.adsdk.pFY.gb.gb;

import android.graphics.Path;
import com.bytedance.adsdk.pFY.ax.pFY.id;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class Rct implements Db, LQ {
    private final com.bytedance.adsdk.pFY.ax.pFY.id cHk;
    private final String gq;
    private final Path gb = new Path();
    private final Path pFY = new Path();
    private final Path ax = new Path();
    private final List<Db> jK = new ArrayList();

    @Override // com.bytedance.adsdk.pFY.gb.gb.LQ
    public void gb(ListIterator<ax> listIterator) {
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        while (listIterator.hasPrevious()) {
            ax axVarPrevious = listIterator.previous();
            if (axVarPrevious instanceof Db) {
                this.jK.add((Db) axVarPrevious);
                listIterator.remove();
            }
        }
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.pFY.gb.gb.Rct$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] gb;

        static {
            int[] iArr = new int[id.gb.values().length];
            gb = iArr;
            try {
                iArr[id.gb.MERGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                gb[id.gb.ADD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                gb[id.gb.SUBTRACT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                gb[id.gb.INTERSECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                gb[id.gb.EXCLUDE_INTERSECTIONS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    @Override // com.bytedance.adsdk.pFY.gb.gb.Db
    public Path gq() {
        this.ax.reset();
        if (this.cHk.ax()) {
            return this.ax;
        }
        int i = AnonymousClass1.gb[this.cHk.pFY().ordinal()];
        if (i == 1) {
            gb();
        } else if (i == 2) {
            gb(Path.Op.UNION);
        } else if (i == 3) {
            gb(Path.Op.REVERSE_DIFFERENCE);
        } else if (i == 4) {
            gb(Path.Op.INTERSECT);
        } else if (i == 5) {
            gb(Path.Op.XOR);
        }
        return this.ax;
    }

    public Rct(com.bytedance.adsdk.pFY.ax.pFY.id idVar) {
        this.gq = idVar.gb();
        this.cHk = idVar;
    }

    @Override // com.bytedance.adsdk.pFY.gb.gb.ax
    public void gb(List<ax> list, List<ax> list2) {
        for (int i = 0; i < this.jK.size(); i++) {
            this.jK.get(i).gb(list, list2);
        }
    }

    private void gb() {
        for (int i = 0; i < this.jK.size(); i++) {
            this.ax.addPath(this.jK.get(i).gq());
        }
    }

    private void gb(Path.Op op) {
        this.pFY.reset();
        this.gb.reset();
        for (int size = this.jK.size() - 1; size > 0; size--) {
            Db db = this.jK.get(size);
            if (db instanceof gq) {
                gq gqVar = (gq) db;
                List<Db> listPFY = gqVar.pFY();
                for (int size2 = listPFY.size() - 1; size2 >= 0; size2--) {
                    Path pathGq = listPFY.get(size2).gq();
                    pathGq.transform(gqVar.ax());
                    this.pFY.addPath(pathGq);
                }
            } else {
                this.pFY.addPath(db.gq());
            }
        }
        Db db2 = this.jK.get(0);
        if (db2 instanceof gq) {
            gq gqVar2 = (gq) db2;
            List<Db> listPFY2 = gqVar2.pFY();
            for (int i = 0; i < listPFY2.size(); i++) {
                Path pathGq2 = listPFY2.get(i).gq();
                pathGq2.transform(gqVar2.ax());
                this.gb.addPath(pathGq2);
            }
        } else {
            this.gb.set(db2.gq());
        }
        this.ax.op(this.gb, this.pFY, op);
    }
}
