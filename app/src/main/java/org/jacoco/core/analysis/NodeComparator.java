package org.jacoco.core.analysis;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import org.jacoco.core.analysis.ICoverageNode;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class NodeComparator implements Comparator<ICoverageNode>, Serializable {
    private static final long serialVersionUID = 8550521643608826519L;
    private final Comparator<ICounter> counterComparator;
    private final ICoverageNode.CounterEntity entity;

    public class IL1Iii extends NodeComparator {
        private static final long serialVersionUID = -5515272752138802838L;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ Comparator f19000ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ Comparator f19001;

        @Override // org.jacoco.core.analysis.NodeComparator, java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(ICoverageNode iCoverageNode, ICoverageNode iCoverageNode2) {
            androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(iCoverageNode);
            androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(iCoverageNode2);
            return compare2((ICoverageNode) null, (ICoverageNode) null);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IL1Iii(Comparator comparator, ICoverageNode.CounterEntity counterEntity, Comparator comparator2, Comparator comparator3) {
            super(comparator, counterEntity);
            this.f19000ill = comparator2;
            this.f19001 = comparator3;
        }

        @Override // org.jacoco.core.analysis.NodeComparator
        /* JADX INFO: renamed from: compare, reason: avoid collision after fix types in other method */
        public int compare2(ICoverageNode iCoverageNode, ICoverageNode iCoverageNode2) {
            int iCompare = this.f19000ill.compare(iCoverageNode, iCoverageNode2);
            return iCompare == 0 ? this.f19001.compare(iCoverageNode, iCoverageNode2) : iCompare;
        }
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(ICoverageNode iCoverageNode, ICoverageNode iCoverageNode2) {
        androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(iCoverageNode);
        androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(iCoverageNode2);
        return compare2((ICoverageNode) null, (ICoverageNode) null);
    }

    /* JADX INFO: renamed from: compare, reason: avoid collision after fix types in other method */
    public int compare2(ICoverageNode iCoverageNode, ICoverageNode iCoverageNode2) {
        iCoverageNode.IL1Iii(this.entity);
        iCoverageNode2.IL1Iii(this.entity);
        return this.counterComparator.compare(null, null);
    }

    public NodeComparator second(Comparator<ICoverageNode> comparator) {
        return new IL1Iii(null, null, this, comparator);
    }

    public <T extends ICoverageNode> List<T> sort(Collection<T> collection) {
        ArrayList arrayList = new ArrayList(collection);
        Collections.sort(arrayList, this);
        return arrayList;
    }

    public NodeComparator(Comparator<ICounter> comparator, ICoverageNode.CounterEntity counterEntity) {
        this.counterComparator = comparator;
        this.entity = counterEntity;
    }
}
