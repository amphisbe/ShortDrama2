package androidx.media3.extractor.text;

import androidx.media3.common.util.Consumer;
import androidx.media3.extractor.text.SubtitleParser;
import com.google.common.collect.ImmutableList;
import java.util.Objects;

/* JADX INFO: renamed from: androidx.media3.extractor.text.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract /* synthetic */ class lLi1LL {
    public static void I1I(SubtitleParser subtitleParser) {
    }

    public static void IL1Iii(SubtitleParser subtitleParser, byte[] bArr, SubtitleParser.OutputOptions outputOptions, Consumer consumer) {
        subtitleParser.parse(bArr, 0, bArr.length, outputOptions, consumer);
    }

    public static Subtitle ILil(SubtitleParser subtitleParser, byte[] bArr, int i, int i2) {
        final ImmutableList.IL1Iii iL1IiiBuilder = ImmutableList.builder();
        SubtitleParser.OutputOptions outputOptions = SubtitleParser.OutputOptions.ALL;
        Objects.requireNonNull(iL1IiiBuilder);
        subtitleParser.parse(bArr, i, i2, outputOptions, new Consumer() { // from class: androidx.media3.extractor.text.I丨L
            @Override // androidx.media3.common.util.Consumer
            public final void accept(Object obj) {
                iL1IiiBuilder.IL1Iii((CuesWithTiming) obj);
            }
        });
        return new CuesWithTimingSubtitle(iL1IiiBuilder.Ilil());
    }
}
