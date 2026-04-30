package org.jacoco.core.analysis;

import androidx.privacysandbox.ads.adservices.topics.IL1Iii;
import java.io.Serializable;
import java.util.Comparator;
import org.jacoco.core.analysis.ICounter;
import org.jacoco.core.analysis.ICoverageNode;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class CounterComparator implements Comparator<ICounter>, Serializable {
    private static final long serialVersionUID = -3777463066252746748L;
    private final boolean reverse;
    private final ICounter.CounterValue value;
    public static final CounterComparator TOTALITEMS = new CounterComparator(ICounter.CounterValue.TOTALCOUNT);
    public static final CounterComparator COVEREDITEMS = new CounterComparator(ICounter.CounterValue.COVEREDCOUNT);
    public static final CounterComparator MISSEDITEMS = new CounterComparator(ICounter.CounterValue.MISSEDCOUNT);
    public static final CounterComparator COVEREDRATIO = new CounterComparator(ICounter.CounterValue.COVEREDRATIO);
    public static final CounterComparator MISSEDRATIO = new CounterComparator(ICounter.CounterValue.MISSEDRATIO);

    private CounterComparator(ICounter.CounterValue counterValue) {
        this(counterValue, false);
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(ICounter iCounter, ICounter iCounter2) {
        IL1Iii.IL1Iii(iCounter);
        IL1Iii.IL1Iii(iCounter2);
        return compare2((ICounter) null, (ICounter) null);
    }

    private CounterComparator(ICounter.CounterValue counterValue, boolean z) {
        this.value = counterValue;
        this.reverse = z;
    }

    /* JADX INFO: renamed from: compare, reason: avoid collision after fix types in other method */
    public int compare2(ICounter iCounter, ICounter iCounter2) {
        int iCompare = Double.compare(iCounter.IL1Iii(this.value), iCounter2.IL1Iii(this.value));
        return this.reverse ? -iCompare : iCompare;
    }

    public NodeComparator on(ICoverageNode.CounterEntity counterEntity) {
        return new NodeComparator(this, counterEntity);
    }

    public CounterComparator reverse() {
        return new CounterComparator(this.value, !this.reverse);
    }
}
