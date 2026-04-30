package IlILI;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.mp4.SlowMotionData;
import com.google.android.exoplayer2.metadata.mp4.SmtaMetadataEntry;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSortedMap;
import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: renamed from: IlILI.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class iILLL1 implements IiL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final ImmutableSortedMap f21734IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final float f21735ILil;

    public static float I1I(Format format) {
        Metadata metadata = format.metadata;
        if (metadata == null) {
            return -3.4028235E38f;
        }
        for (int i = 0; i < metadata.length(); i++) {
            Metadata.Entry entry = metadata.get(i);
            if (entry instanceof SmtaMetadataEntry) {
                return ((SmtaMetadataEntry) entry).captureFrameRate;
            }
        }
        return -3.4028235E38f;
    }

    public static ImmutableList ILil(Format format) {
        ArrayList arrayList = new ArrayList();
        Metadata metadata = format.metadata;
        if (metadata != null) {
            for (int i = 0; i < metadata.length(); i++) {
                Metadata.Entry entry = metadata.get(i);
                if (entry instanceof SlowMotionData) {
                    arrayList.addAll(((SlowMotionData) entry).segments);
                }
            }
        }
        return ImmutableList.sortedCopyOf(SlowMotionData.Segment.BY_START_THEN_END_THEN_DIVISOR, arrayList);
    }

    @Override // IlILI.IiL
    public float getSpeed(long j) {
        Assertions.checkArgument(j >= 0);
        Map.Entry entryFloorEntry = this.f21734IL1Iii.floorEntry(Long.valueOf(j));
        return entryFloorEntry != null ? ((Float) entryFloorEntry.getValue()).floatValue() : this.f21735ILil;
    }

    public iILLL1(Format format) {
        float f;
        float fI1I = I1I(format);
        if (fI1I == -3.4028235E38f) {
            f = 1.0f;
        } else {
            f = fI1I / 30.0f;
        }
        this.f21735ILil = f;
        this.f21734IL1Iii = IL1Iii(format, f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ImmutableSortedMap IL1Iii(Format format, float f) {
        ImmutableList immutableListILil = ILil(format);
        if (immutableListILil.isEmpty()) {
            return ImmutableSortedMap.of();
        }
        TreeMap treeMap = new TreeMap();
        for (int i = 0; i < immutableListILil.size(); i++) {
            treeMap.put(Long.valueOf(Util.msToUs(((SlowMotionData.Segment) immutableListILil.get(i)).startTimeMs)), Float.valueOf(f / r3.speedDivisor));
        }
        for (int i2 = 0; i2 < immutableListILil.size(); i2++) {
            SlowMotionData.Segment segment = (SlowMotionData.Segment) immutableListILil.get(i2);
            if (!treeMap.containsKey(Long.valueOf(Util.msToUs(segment.endTimeMs)))) {
                treeMap.put(Long.valueOf(Util.msToUs(segment.endTimeMs)), Float.valueOf(f));
            }
        }
        return ImmutableSortedMap.copyOf((Map) treeMap);
    }
}
