package p248il1;

import android.content.Context;
import android.os.Message;
import ilililIi.ILil;
import java.util.List;
import p125i.LlLI1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public interface I1I {
    long I1I();

    void IL1Iii(float f, boolean z);

    void ILil(float f, boolean z);

    void Ilil(Context context, Message message, List<Object> list, LlLI1 llLI1);

    /* JADX INFO: renamed from: I丨L */
    boolean mo16321IL();

    /* JADX INFO: renamed from: I丨iL */
    void mo16322IiL(boolean z);

    /* JADX INFO: renamed from: L丨1丨1丨I */
    void mo16324L11I();

    int getBufferedPercentage();

    long getCurrentPosition();

    long getDuration();

    int getVideoHeight();

    int getVideoSarDen();

    int getVideoSarNum();

    int getVideoWidth();

    /* JADX INFO: renamed from: iI丨LLL1 */
    void mo16325iILLL1(Message message);

    boolean isPlaying();

    /* JADX INFO: renamed from: l丨Li1LL */
    ILil mo16327lLi1LL();

    void pause();

    void release();

    void seekTo(long j);

    void start();

    void stop();
}
