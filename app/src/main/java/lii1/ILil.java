package lii1;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.Surface;
import ilililIi.ILil;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import p125i.Lil;
import p125i.LlLI1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract class ILil implements ILil.lLi1LL, ILil.InterfaceC1063ILil, ILil.IL1Iii, ILil.iILLL1, ILil.I1I, ILil.L11I, ILil.IL, com.shuyu.gsyvideoplayer.video.base.IL1Iii {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public Handler f31301I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public Context f31302IL1Iii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public int f31303ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public L11I f31304ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public WeakReference f31305Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public WeakReference f17117IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public p248il1.I1I f17118IiL;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public boolean f31307LlLI1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public int f17122lIiI;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public List f17124lLi1LL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public String f17121iILLL1 = "";

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public int f17120L11I = 0;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public int f17125il = 0;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public int f17119Ll1 = -22;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public int f17116ILl = 8000;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public boolean f31306Lil = false;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public Runnable f17123llL1ii = new IiL();

    public class I1I implements Runnable {
        public I1I() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ILil.this.m13171L111();
            if (ILil.this.llliI() != null) {
                ILil.this.llliI().onSeekComplete();
            }
        }
    }

    public class IL1Iii implements Runnable {
        public IL1Iii() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ILil.this.m13171L111();
            if (ILil.this.llliI() != null) {
                ILil.this.llliI().onPrepared();
            }
        }
    }

    /* JADX INFO: renamed from: lii1.ILil$ILil, reason: collision with other inner class name */
    public class RunnableC1097ILil implements Runnable {
        public RunnableC1097ILil() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ILil.this.m13171L111();
            if (ILil.this.llliI() != null) {
                ILil.this.llliI().onAutoCompletion();
            }
        }
    }

    /* JADX INFO: renamed from: lii1.ILil$I丨L, reason: invalid class name */
    public class IL implements Runnable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ int f17130ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ int f17131;

        public IL(int i, int i2) {
            this.f17130ill = i;
            this.f17131 = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            ILil.this.m13171L111();
            if (ILil.this.llliI() != null) {
                ILil.this.llliI().onError(this.f17130ill, this.f17131);
            }
        }
    }

    /* JADX INFO: renamed from: lii1.ILil$I丨iL, reason: invalid class name */
    public class IiL implements Runnable {
        public IiL() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ILil.this.llliI() != null) {
                p050LL111l.ILil.IL1Iii("time out for error listener");
                ILil.this.llliI().onError(-192, -192);
            }
        }
    }

    /* JADX INFO: renamed from: lii1.ILil$L丨1丨1丨I, reason: invalid class name */
    public class L11I extends Handler {
        public L11I(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            int i = message.what;
            if (i == 0) {
                ILil.this.m13169IIi(message);
                ILil iLil = ILil.this;
                if (iLil.f31307LlLI1) {
                    iLil.m13173LlIl();
                    return;
                }
                return;
            }
            if (i != 2) {
                if (i == 3) {
                    ILil.this.m13172LIll(message);
                    return;
                }
                return;
            }
            p248il1.I1I i1i = ILil.this.f17118IiL;
            if (i1i != null) {
                i1i.release();
            }
            ILil.this.getClass();
            ILil iLil2 = ILil.this;
            iLil2.f17122lIiI = 0;
            iLil2.m13180(false);
            ILil.this.m13171L111();
        }
    }

    /* JADX INFO: renamed from: lii1.ILil$iI丨LLL1, reason: invalid class name */
    public class iILLL1 implements Runnable {
        public iILLL1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ILil.this.llliI() != null) {
                ILil.this.llliI().onVideoSizeChanged();
            }
        }
    }

    /* JADX INFO: renamed from: lii1.ILil$l丨Li1LL, reason: invalid class name */
    public class lLi1LL implements Runnable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ int f17135ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ int f17136;

        public lLi1LL(int i, int i2) {
            this.f17135ill = i;
            this.f17136 = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            ILil iLil = ILil.this;
            if (iLil.f31307LlLI1) {
                int i = this.f17135ill;
                if (i == 701) {
                    iLil.m13173LlIl();
                } else if (i == 702) {
                    iLil.m13171L111();
                }
            }
            if (ILil.this.llliI() != null) {
                ILil.this.llliI().onInfo(this.f17135ill, this.f17136);
            }
        }
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public final void m13169IIi(Message message) {
        try {
            this.f17120L11I = 0;
            this.f17125il = 0;
            p248il1.I1I i1i = this.f17118IiL;
            if (i1i != null) {
                i1i.release();
            }
            this.f17118IiL = llI();
            m13178();
            p248il1.I1I i1i2 = this.f17118IiL;
            if (i1i2 instanceof p248il1.IL1Iii) {
                ((p248il1.IL1Iii) i1i2).ILL(null);
            }
            this.f17118IiL.Ilil(this.f31302IL1Iii, message, this.f17124lLi1LL, null);
            m13180(this.f31306Lil);
            ilililIi.ILil iLilMo16327lLi1LL = this.f17118IiL.mo16327lLi1LL();
            iLilMo16327lLi1LL.setOnCompletionListener(this);
            iLilMo16327lLi1LL.setOnBufferingUpdateListener(this);
            iLilMo16327lLi1LL.IL1Iii(true);
            iLilMo16327lLi1LL.setOnPreparedListener(this);
            iLilMo16327lLi1LL.setOnSeekCompleteListener(this);
            iLilMo16327lLi1LL.setOnErrorListener(this);
            iLilMo16327lLi1LL.setOnInfoListener(this);
            iLilMo16327lLi1LL.setOnVideoSizeChangedListener(this);
            iLilMo16327lLi1LL.ILil();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.IL1Iii
    /* JADX INFO: renamed from: 丨丨丨1丨 */
    public boolean mo90331() {
        return false;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.IL1Iii
    public void I11L(int i) {
        this.f17119Ll1 = i;
    }

    @Override // ilililIi.ILil.iILLL1
    public void I11li1(ilililIi.ILil iLil) {
        this.f31301I1I.post(new I1I());
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.IL1Iii
    public long I1I() {
        p248il1.I1I i1i = this.f17118IiL;
        if (i1i != null) {
            return i1i.I1I();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public void m13168IIiI() {
        p248il1.I1I i1i = this.f17118IiL;
        if (i1i != null) {
            i1i.stop();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.IL1Iii
    public void IL1Iii(float f, boolean z) {
        p248il1.I1I i1i = this.f17118IiL;
        if (i1i != null) {
            i1i.IL1Iii(f, z);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.IL1Iii
    public int ILL() {
        return 10001;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.IL1Iii
    public void ILil(float f, boolean z) {
        p248il1.I1I i1i = this.f17118IiL;
        if (i1i != null) {
            i1i.ILil(f, z);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.IL1Iii
    /* JADX INFO: renamed from: IL丨丨l */
    public void mo9022ILl(p200II.IL1Iii iL1Iii) {
        if (iL1Iii == null) {
            this.f17117IL = null;
        } else {
            this.f17117IL = new WeakReference(iL1Iii);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.IL1Iii
    public void Ilil(String str) {
        this.f17121iILLL1 = str;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.IL1Iii
    /* JADX INFO: renamed from: I丨L */
    public boolean mo9023IL() {
        p248il1.I1I i1i = this.f17118IiL;
        if (i1i != null) {
            return i1i.mo16321IL();
        }
        return false;
    }

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final void m13170L11(Message message) {
        p248il1.I1I i1i = this.f17118IiL;
        if (i1i != null) {
            i1i.mo16325iILLL1(message);
        }
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public void m13171L111() {
        p050LL111l.ILil.IL1Iii("cancelTimeOutBuffer");
        if (this.f31307LlLI1) {
            this.f31301I1I.removeCallbacks(this.f17123llL1ii);
        }
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public final void m13172LIll(Message message) {
        p248il1.I1I i1i;
        if (message.obj == null || (i1i = this.f17118IiL) == null) {
            return;
        }
        i1i.mo16324L11I();
    }

    @Override // ilililIi.ILil.lLi1LL
    public void Lil(ilililIi.ILil iLil) {
        this.f31301I1I.post(new IL1Iii());
    }

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public void m13173LlIl() {
        p050LL111l.ILil.IL1Iii("startTimeOutBuffer");
        this.f31301I1I.postDelayed(this.f17123llL1ii, this.f17116ILl);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.IL1Iii
    public void LlLI1(Surface surface) {
        Message message = new Message();
        message.what = 1;
        message.obj = surface;
        m13170L11(message);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.IL1Iii
    /* JADX INFO: renamed from: Ll丨1 */
    public void mo9024Ll1(int i) {
        this.f17125il = i;
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public void m13174L1l() {
        this.f31304ILil = new L11I(Looper.getMainLooper());
        this.f31301I1I = new Handler();
    }

    @Override // ilililIi.ILil.InterfaceC1063ILil
    /* JADX INFO: renamed from: L丨lLLL */
    public void mo10703LlLLL(ilililIi.ILil iLil) {
        this.f31301I1I.post(new RunnableC1097ILil());
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.IL1Iii
    public int getBufferedPercentage() {
        p248il1.I1I i1i = this.f17118IiL;
        if (i1i != null) {
            return i1i.getBufferedPercentage();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.IL1Iii
    public long getCurrentPosition() {
        p248il1.I1I i1i = this.f17118IiL;
        if (i1i != null) {
            return i1i.getCurrentPosition();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.IL1Iii
    public int getCurrentVideoHeight() {
        return this.f17125il;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.IL1Iii
    public int getCurrentVideoWidth() {
        return this.f17120L11I;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.IL1Iii
    public long getDuration() {
        p248il1.I1I i1i = this.f17118IiL;
        if (i1i != null) {
            return i1i.getDuration();
        }
        return 0L;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.IL1Iii
    public int getVideoHeight() {
        p248il1.I1I i1i = this.f17118IiL;
        if (i1i != null) {
            return i1i.getVideoHeight();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.IL1Iii
    public int getVideoSarDen() {
        p248il1.I1I i1i = this.f17118IiL;
        if (i1i != null) {
            return i1i.getVideoSarDen();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.IL1Iii
    public int getVideoSarNum() {
        p248il1.I1I i1i = this.f17118IiL;
        if (i1i != null) {
            return i1i.getVideoSarNum();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.IL1Iii
    public int getVideoWidth() {
        p248il1.I1I i1i = this.f17118IiL;
        if (i1i != null) {
            return i1i.getVideoWidth();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.IL1Iii
    public void iIi1(int i) {
        this.f17120L11I = i;
    }

    @Override // ilililIi.ILil.IL
    public boolean iIlLiL(ilililIi.ILil iLil, int i, int i2) {
        this.f31301I1I.post(new lLi1LL(i, i2));
        return false;
    }

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public void m13175ill(Message message) {
        this.f31304ILil.sendMessage(message);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.IL1Iii
    public boolean isPlaying() {
        p248il1.I1I i1i = this.f17118IiL;
        if (i1i != null) {
            return i1i.isPlaying();
        }
        return false;
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public p248il1.I1I m13176l1IIi1() {
        return this.f17118IiL;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.IL1Iii
    /* JADX INFO: renamed from: lIi丨I */
    public void mo9027lIiI(p200II.IL1Iii iL1Iii) {
        if (iL1Iii == null) {
            this.f31305Ilil = null;
        } else {
            this.f31305Ilil = new WeakReference(iL1Iii);
        }
    }

    @Override // ilililIi.ILil.I1I
    /* JADX INFO: renamed from: lI丨lii */
    public boolean mo10702lIlii(ilililIi.ILil iLil, int i, int i2) {
        this.f31301I1I.post(new IL(i, i2));
        return true;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.IL1Iii
    public p200II.IL1Iii llliI() {
        WeakReference weakReference = this.f17117IL;
        if (weakReference == null) {
            return null;
        }
        return (p200II.IL1Iii) weakReference.get();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.IL1Iii
    /* JADX INFO: renamed from: l丨Li1LL */
    public int mo9029lLi1LL() {
        return this.f31303ILL;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.IL1Iii
    public void pause() {
        p248il1.I1I i1i = this.f17118IiL;
        if (i1i != null) {
            i1i.pause();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.IL1Iii
    public void seekTo(long j) {
        p248il1.I1I i1i = this.f17118IiL;
        if (i1i != null) {
            i1i.seekTo(j);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.IL1Iii
    public void start() {
        p248il1.I1I i1i = this.f17118IiL;
        if (i1i != null) {
            i1i.start();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.IL1Iii
    /* JADX INFO: renamed from: 丨il */
    public p200II.IL1Iii mo9030il() {
        WeakReference weakReference = this.f31305Ilil;
        if (weakReference == null) {
            return null;
        }
        return (p200II.IL1Iii) weakReference.get();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.IL1Iii
    /* JADX INFO: renamed from: 丨lL */
    public void mo9031lL(Surface surface) {
        Message message = new Message();
        message.what = 3;
        message.obj = surface;
        m13175ill(message);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.IL1Iii
    /* JADX INFO: renamed from: 丨l丨 */
    public void mo9032l() {
        Message message = new Message();
        message.what = 2;
        m13175ill(message);
        this.f17121iILLL1 = "";
        this.f17119Ll1 = -22;
    }

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public void m13180(boolean z) {
        this.f31306Lil = z;
        p248il1.I1I i1i = this.f17118IiL;
        if (i1i != null) {
            i1i.mo16322IiL(z);
        }
    }

    @Override // ilililIi.ILil.L11I
    /* JADX INFO: renamed from: I丨iL */
    public void mo10704IiL(ilililIi.ILil iLil, int i, int i2, int i3, int i4) {
        this.f17120L11I = iLil.getVideoWidth();
        this.f17125il = iLil.getVideoHeight();
        this.f31301I1I.post(new iILLL1());
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.IL1Iii
    /* JADX INFO: renamed from: L丨1丨1丨I */
    public boolean mo9025L11I(Context context, File file, String str) {
        m13178();
        return false;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.IL1Iii
    /* JADX INFO: renamed from: iI丨LLL1 */
    public void mo9026iILLL1(String str, Map map, boolean z, float f, boolean z2, File file, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Message message = new Message();
        message.what = 0;
        message.obj = new II1l.IL1Iii(str, map, z, f, z2, file, str2);
        m13175ill(message);
    }

    public p248il1.I1I llI() {
        return p248il1.lLi1LL.IL1Iii();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.IL1Iii
    /* JADX INFO: renamed from: ll丨L1ii */
    public void mo9028llL1ii(Context context, File file, String str) {
        m13179LLlI1(context, file, str);
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public void m13177iILLl(Context context) {
        this.f31302IL1Iii = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public LlLI1 m13178() {
        Lil.IL1Iii();
        return null;
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public void m13179LLlI1(Context context, File file, String str) {
        m13178();
    }
}
