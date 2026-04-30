package p236i1iIiI;

import android.content.Context;
import android.net.TrafficStats;
import android.net.Uri;
import android.os.Message;
import android.view.Surface;
import androidx.media3.common.Player;
import androidx.media3.exoplayer.video.PlaceholderSurface;
import com.novelah.page.video.exosubtitle.GSYExoSubTitlePlayer;
import java.util.List;
import p125i.LlLI1;
import p248il1.IL1Iii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class ILil extends IL1Iii {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public Surface f33505I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public Context f33506IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public GSYExoSubTitlePlayer f33507ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public PlaceholderSurface f19762IL;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public long f33508Ilil = 0;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public long f19763lLi1LL = 0;

    @Override // p248il1.I1I
    public void ILil(float f, boolean z) {
    }

    @Override // p248il1.I1I
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean mo16321IL() {
        return false;
    }

    @Override // p248il1.I1I
    public long I1I() {
        if (this.f33507ILil != null) {
            return m16326lIiI(this.f33506IL1Iii);
        }
        return 0L;
    }

    @Override // p248il1.I1I
    public void IL1Iii(float f, boolean z) {
        GSYExoSubTitlePlayer gSYExoSubTitlePlayer = this.f33507ILil;
        if (gSYExoSubTitlePlayer != null) {
            try {
                gSYExoSubTitlePlayer.m15545LlLLL(f, 1.0f);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public void m16320ILl(Player.Listener listener) {
        GSYExoSubTitlePlayer gSYExoSubTitlePlayer = this.f33507ILil;
        if (gSYExoSubTitlePlayer != null) {
            gSYExoSubTitlePlayer.m8411iIl1il(listener);
        }
    }

    @Override // p248il1.I1I
    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public void mo16322IiL(boolean z) {
        GSYExoSubTitlePlayer gSYExoSubTitlePlayer = this.f33507ILil;
        if (gSYExoSubTitlePlayer != null) {
            if (z) {
                gSYExoSubTitlePlayer.LL1IL(0.0f, 0.0f);
            } else {
                gSYExoSubTitlePlayer.LL1IL(1.0f, 1.0f);
            }
        }
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public void m16323Ll1(Player.Listener listener) {
        GSYExoSubTitlePlayer gSYExoSubTitlePlayer = this.f33507ILil;
        if (gSYExoSubTitlePlayer != null) {
            gSYExoSubTitlePlayer.m8412i11LL(listener);
        }
    }

    @Override // p248il1.I1I
    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void mo16324L11I() {
        if (this.f33505I1I != null) {
            this.f33505I1I = null;
        }
    }

    @Override // p248il1.I1I
    public int getBufferedPercentage() {
        GSYExoSubTitlePlayer gSYExoSubTitlePlayer = this.f33507ILil;
        if (gSYExoSubTitlePlayer != null) {
            return gSYExoSubTitlePlayer.m15544L11I();
        }
        return 0;
    }

    @Override // p248il1.I1I
    public long getCurrentPosition() {
        GSYExoSubTitlePlayer gSYExoSubTitlePlayer = this.f33507ILil;
        if (gSYExoSubTitlePlayer != null) {
            return gSYExoSubTitlePlayer.m15550il();
        }
        return 0L;
    }

    @Override // p248il1.I1I
    public long getDuration() {
        GSYExoSubTitlePlayer gSYExoSubTitlePlayer = this.f33507ILil;
        if (gSYExoSubTitlePlayer != null) {
            return gSYExoSubTitlePlayer.ILL();
        }
        return 0L;
    }

    @Override // p248il1.I1I
    public int getVideoHeight() {
        GSYExoSubTitlePlayer gSYExoSubTitlePlayer = this.f33507ILil;
        if (gSYExoSubTitlePlayer != null) {
            return gSYExoSubTitlePlayer.getVideoHeight();
        }
        return 0;
    }

    @Override // p248il1.I1I
    public int getVideoSarDen() {
        GSYExoSubTitlePlayer gSYExoSubTitlePlayer = this.f33507ILil;
        if (gSYExoSubTitlePlayer != null) {
            return gSYExoSubTitlePlayer.m15543Ll1();
        }
        return 1;
    }

    @Override // p248il1.I1I
    public int getVideoSarNum() {
        GSYExoSubTitlePlayer gSYExoSubTitlePlayer = this.f33507ILil;
        if (gSYExoSubTitlePlayer != null) {
            return gSYExoSubTitlePlayer.m15546lIiI();
        }
        return 1;
    }

    @Override // p248il1.I1I
    public int getVideoWidth() {
        GSYExoSubTitlePlayer gSYExoSubTitlePlayer = this.f33507ILil;
        if (gSYExoSubTitlePlayer != null) {
            return gSYExoSubTitlePlayer.getVideoWidth();
        }
        return 0;
    }

    @Override // p248il1.I1I
    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void mo16325iILLL1(Message message) {
        GSYExoSubTitlePlayer gSYExoSubTitlePlayer = this.f33507ILil;
        if (gSYExoSubTitlePlayer == null) {
            return;
        }
        Object obj = message.obj;
        if (obj == null) {
            gSYExoSubTitlePlayer.m15547lIII(this.f19762IL);
            return;
        }
        Surface surface = (Surface) obj;
        this.f33505I1I = surface;
        gSYExoSubTitlePlayer.m15547lIII(surface);
    }

    @Override // p248il1.I1I
    public boolean isPlaying() {
        GSYExoSubTitlePlayer gSYExoSubTitlePlayer = this.f33507ILil;
        if (gSYExoSubTitlePlayer != null) {
            return gSYExoSubTitlePlayer.m15541ILl();
        }
        return false;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final long m16326lIiI(Context context) {
        if (context == null) {
            return 0L;
        }
        long totalRxBytes = TrafficStats.getUidRxBytes(context.getApplicationInfo().uid) == -1 ? 0L : TrafficStats.getTotalRxBytes() / 1024;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = jCurrentTimeMillis - this.f19763lLi1LL;
        if (j == 0) {
            return j;
        }
        long j2 = ((totalRxBytes - this.f33508Ilil) * 1000) / j;
        this.f19763lLi1LL = jCurrentTimeMillis;
        this.f33508Ilil = totalRxBytes;
        return j2;
    }

    @Override // p248il1.I1I
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public ilililIi.ILil mo16327lLi1LL() {
        return this.f33507ILil;
    }

    @Override // p248il1.I1I
    public void pause() {
        GSYExoSubTitlePlayer gSYExoSubTitlePlayer = this.f33507ILil;
        if (gSYExoSubTitlePlayer != null) {
            gSYExoSubTitlePlayer.Lil();
        }
    }

    @Override // p248il1.I1I
    public void release() {
        GSYExoSubTitlePlayer gSYExoSubTitlePlayer = this.f33507ILil;
        if (gSYExoSubTitlePlayer != null) {
            gSYExoSubTitlePlayer.m15547lIII(null);
            this.f33507ILil.release();
            this.f33507ILil = null;
        }
        PlaceholderSurface placeholderSurface = this.f19762IL;
        if (placeholderSurface != null) {
            placeholderSurface.release();
            this.f19762IL = null;
        }
        this.f33508Ilil = 0L;
        this.f19763lLi1LL = 0L;
    }

    @Override // p248il1.I1I
    public void seekTo(long j) {
        GSYExoSubTitlePlayer gSYExoSubTitlePlayer = this.f33507ILil;
        if (gSYExoSubTitlePlayer != null) {
            gSYExoSubTitlePlayer.m15548lIlii(j);
        }
    }

    @Override // p248il1.I1I
    public void start() {
        GSYExoSubTitlePlayer gSYExoSubTitlePlayer = this.f33507ILil;
        if (gSYExoSubTitlePlayer != null) {
            gSYExoSubTitlePlayer.m15542L111();
        }
    }

    @Override // p248il1.I1I
    public void stop() {
        GSYExoSubTitlePlayer gSYExoSubTitlePlayer = this.f33507ILil;
        if (gSYExoSubTitlePlayer != null) {
            gSYExoSubTitlePlayer.m15553LLlI1();
        }
    }

    @Override // p248il1.I1I
    public void Ilil(Context context, Message message, List list, LlLI1 llLI1) {
        this.f33506IL1Iii = context.getApplicationContext();
        GSYExoSubTitlePlayer gSYExoSubTitlePlayer = new GSYExoSubTitlePlayer(context);
        this.f33507ILil = gSYExoSubTitlePlayer;
        gSYExoSubTitlePlayer.iIi1(3);
        boolean z = false;
        if (this.f19762IL == null) {
            this.f19762IL = PlaceholderSurface.newInstanceV17(context, false);
        }
        IL1Iii iL1Iii = (IL1Iii) message.obj;
        try {
            this.f33507ILil.llliI(iL1Iii.m221iILLL1());
            if (iL1Iii.m16318IiL() != null && !iL1Iii.m16318IiL().isEmpty()) {
                this.f33507ILil.LI11(iL1Iii.m16318IiL());
            }
            GSYExoSubTitlePlayer gSYExoSubTitlePlayer2 = this.f33507ILil;
            if (iL1Iii.ILil() != null && iL1Iii.ILil().size() > 0) {
                z = true;
            }
            gSYExoSubTitlePlayer2.m155541(z);
            if (iL1Iii.m222lLi1LL() && llLI1 != null) {
                llLI1.IL1Iii(context, this.f33507ILil, iL1Iii.Ilil(), iL1Iii.ILil(), iL1Iii.IL1Iii());
            } else {
                this.f33507ILil.iIlLiL(iL1Iii.m222lLi1LL());
                this.f33507ILil.I11li1(iL1Iii.IL1Iii());
                this.f33507ILil.m15552l(iL1Iii.I1I());
                this.f33507ILil.I11L(context, Uri.parse(iL1Iii.Ilil()), iL1Iii.ILil());
            }
            if (iL1Iii.m220IL() != 1.0f && iL1Iii.m220IL() > 0.0f) {
                this.f33507ILil.m15545LlLLL(iL1Iii.m220IL(), 1.0f);
            }
            if (iL1Iii.m16319L11I() != null) {
                this.f33507ILil.LiL1(iL1Iii.m16319L11I());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        m16420il(iL1Iii);
    }
}
