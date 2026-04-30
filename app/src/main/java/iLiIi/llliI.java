package iLiIi;

import android.app.usage.UsageEvents;
import android.app.usage.UsageStats;
import android.app.usage.UsageStatsManager;
import android.content.Context;
import androidx.core.content.ContextCompat;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class llliI {

    public static class IL1Iii implements Iterator {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final UsageEvents f15411ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public LlLLL f15412 = IL1Iii();

        public final LlLLL IL1Iii() {
            LlLLL llLLL = null;
            while (llLLL == null && this.f15411ill.hasNextEvent()) {
                UsageEvents.Event event = new UsageEvents.Event();
                this.f15411ill.getNextEvent(event);
                String packageName = event.getPackageName();
                switch (event.getEventType()) {
                    case 12:
                        if (AbstractC3369lIII.m10261IL(packageName)) {
                            llLLL = new LlLLL(event.getPackageName(), event.getTimeStamp());
                        }
                        break;
                }
            }
            return llLLL;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f15412 != null;
        }

        @Override // java.util.Iterator
        public final Object next() {
            LlLLL llLLL = this.f15412;
            if (llLLL == null) {
                return null;
            }
            this.f15412 = IL1Iii();
            return llLLL;
        }

        public IL1Iii(UsageEvents usageEvents) {
            this.f15411ill = usageEvents;
        }
    }

    public static Set IL1Iii(Context context) {
        if (l.IL1Iii(context)) {
            return Collections.EMPTY_SET;
        }
        UsageStatsManager usageStatsManager = (UsageStatsManager) ContextCompat.getSystemService(context, UsageStatsManager.class);
        if (usageStatsManager == null) {
            return Collections.EMPTY_SET;
        }
        Map<String, UsageStats> mapQueryAndAggregateUsageStats = usageStatsManager.queryAndAggregateUsageStats(System.currentTimeMillis() - 14400000, System.currentTimeMillis());
        HashSet hashSet = new HashSet(mapQueryAndAggregateUsageStats.size());
        for (Map.Entry<String, UsageStats> entry : mapQueryAndAggregateUsageStats.entrySet()) {
            String key = entry.getKey();
            if (AbstractC3369lIII.m10261IL(key)) {
                hashSet.add(new LL1IL(key, entry.getValue().getLastTimeUsed()));
            }
        }
        Collection collectionI1I = LlLI1.I1I(new IL1Iii(usageStatsManager.queryEvents(System.currentTimeMillis() - 14400000, System.currentTimeMillis())));
        HashSet hashSet2 = new HashSet(collectionI1I.size() + hashSet.size());
        hashSet2.addAll(hashSet);
        hashSet2.addAll(collectionI1I);
        return Collections.unmodifiableSet(hashSet2);
    }
}
