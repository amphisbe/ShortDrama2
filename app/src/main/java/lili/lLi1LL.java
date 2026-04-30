package lili;

import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.widget.RemoteViews;
import androidx.browser.trusted.IiL;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.example.mvvm.tools.LogUtil;
import com.novelah.service.PushMessageResponse;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.util.llliI;
import iIilII1.L11I;

/* JADX INFO: renamed from: lili.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class lLi1LL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public String f31311IL1Iii = lLi1LL.class.getSimpleName();

    /* JADX INFO: renamed from: lili.l丨Li1LL$I1I */
    public class I1I extends L11I {

        /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
        public final /* synthetic */ NotificationManagerCompat f17137I1L11L;

        /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
        public final /* synthetic */ String f17138IIiI;

        /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
        public final /* synthetic */ int f17139ILLIi;

        /* JADX INFO: renamed from: LLL, reason: collision with root package name */
        public final /* synthetic */ long f31312LLL;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public final /* synthetic */ Context f17140LlIl;

        /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
        public final /* synthetic */ PendingIntent f17141iI1iI;

        /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
        public final /* synthetic */ String f17142lliiI1;

        public I1I(Context context, String str, String str2, long j, PendingIntent pendingIntent, NotificationManagerCompat notificationManagerCompat, int i) {
            this.f17140LlIl = context;
            this.f17138IIiI = str;
            this.f17142lliiI1 = str2;
            this.f31312LLL = j;
            this.f17141iI1iI = pendingIntent;
            this.f17137I1L11L = notificationManagerCompat;
            this.f17139ILLIi = i;
        }

        @Override // iIilII1.ILL
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public void onResourceReady(Bitmap bitmap, i1.lLi1LL lli1ll) {
            if (bitmap == null || !bitmap.isRecycled()) {
                RemoteViews remoteViewsLil = lLi1LL.this.Lil(this.f17140LlIl);
                remoteViewsLil.setImageViewBitmap(R$id.iv_notify_small, bitmap);
                remoteViewsLil.setTextViewText(R$id.tv_notify_title_small, this.f17138IIiI);
                remoteViewsLil.setTextViewText(R$id.tv_notify_content_small, this.f17142lliiI1);
                RemoteViews remoteViewsI11li1 = lLi1LL.this.I11li1(this.f17140LlIl);
                remoteViewsI11li1.setTextViewText(R$id.tv_notify_title_small, this.f17138IIiI);
                remoteViewsI11li1.setTextViewText(R$id.tv_notify_content_small, this.f17142lliiI1);
                this.f17137I1L11L.notify(this.f17139ILLIi, new NotificationCompat.Builder(this.f17140LlIl, "PUSH_NOTIFY_ID").setChannelId("PUSH_NOTIFY_ID").setSmallIcon(R$drawable.icon_notification).setWhen(this.f31312LLL).setAutoCancel(true).setContentTitle(this.f17138IIiI).setTicker(this.f17142lliiI1).setContentText(this.f17142lliiI1).setContentIntent(this.f17141iI1iI).setCustomContentView(remoteViewsI11li1).setCustomHeadsUpContentView(remoteViewsI11li1).setCustomBigContentView(remoteViewsLil).build());
            }
        }

        @Override // iIilII1.IL1Iii, iIilII1.ILL
        public void onLoadFailed(Drawable drawable) {
            super.onLoadFailed(drawable);
            lLi1LL.this.m13188Ll1(this.f17137I1L11L, this.f17140LlIl, this.f17138IIiI, this.f17142lliiI1, this.f31312LLL, this.f17141iI1iI, this.f17139ILLIi);
        }
    }

    /* JADX INFO: renamed from: lili.l丨Li1LL$IL1Iii */
    public class IL1Iii extends L11I {

        /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
        public final /* synthetic */ NotificationManagerCompat f17144I1L11L;

        /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
        public final /* synthetic */ String f17145IIiI;

        /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
        public final /* synthetic */ int f17146ILLIi;

        /* JADX INFO: renamed from: LLL, reason: collision with root package name */
        public final /* synthetic */ long f31313LLL;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public final /* synthetic */ Context f17147LlIl;

        /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
        public final /* synthetic */ PendingIntent f17148iI1iI;

        /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
        public final /* synthetic */ String f17149lliiI1;

        public IL1Iii(Context context, String str, String str2, long j, PendingIntent pendingIntent, NotificationManagerCompat notificationManagerCompat, int i) {
            this.f17147LlIl = context;
            this.f17145IIiI = str;
            this.f17149lliiI1 = str2;
            this.f31313LLL = j;
            this.f17148iI1iI = pendingIntent;
            this.f17144I1L11L = notificationManagerCompat;
            this.f17146ILLIi = i;
        }

        @Override // iIilII1.ILL
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public void onResourceReady(Bitmap bitmap, i1.lLi1LL lli1ll) {
            if (bitmap == null || !bitmap.isRecycled()) {
                RemoteViews remoteViewsM13189lIiI = lLi1LL.this.m13189lIiI(this.f17147LlIl);
                remoteViewsM13189lIiI.setImageViewBitmap(R$id.iv_notify_small, bitmap);
                remoteViewsM13189lIiI.setTextViewText(R$id.tv_notify_title_small, this.f17145IIiI);
                remoteViewsM13189lIiI.setTextViewText(R$id.tv_notify_content_small, this.f17149lliiI1);
                RemoteViews remoteViewsI11li1 = lLi1LL.this.I11li1(this.f17147LlIl);
                remoteViewsI11li1.setTextViewText(R$id.tv_notify_title_small, this.f17145IIiI);
                remoteViewsI11li1.setTextViewText(R$id.tv_notify_content_small, this.f17149lliiI1);
                this.f17144I1L11L.notify(this.f17146ILLIi, new NotificationCompat.Builder(this.f17147LlIl, "PUSH_NOTIFY_ID").setChannelId("PUSH_NOTIFY_ID").setSmallIcon(R$drawable.icon_notification).setWhen(this.f31313LLL).setAutoCancel(true).setContentTitle(this.f17145IIiI).setTicker(this.f17149lliiI1).setContentText(this.f17149lliiI1).setContentIntent(this.f17148iI1iI).setCustomContentView(remoteViewsI11li1).setCustomHeadsUpContentView(remoteViewsI11li1).setCustomBigContentView(remoteViewsM13189lIiI).build());
            }
        }

        @Override // iIilII1.IL1Iii, iIilII1.ILL
        public void onLoadFailed(Drawable drawable) {
            super.onLoadFailed(drawable);
            lLi1LL.this.m13188Ll1(this.f17144I1L11L, this.f17147LlIl, this.f17145IIiI, this.f17149lliiI1, this.f31313LLL, this.f17148iI1iI, this.f17146ILLIi);
        }
    }

    /* JADX INFO: renamed from: lili.l丨Li1LL$ILil */
    public class ILil extends L11I {

        /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
        public final /* synthetic */ NotificationManagerCompat f17151I1L11L;

        /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
        public final /* synthetic */ String f17152IIiI;

        /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
        public final /* synthetic */ int f17153ILLIi;

        /* JADX INFO: renamed from: LLL, reason: collision with root package name */
        public final /* synthetic */ long f31314LLL;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public final /* synthetic */ Context f17154LlIl;

        /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
        public final /* synthetic */ PendingIntent f17155iI1iI;

        /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
        public final /* synthetic */ String f17156lliiI1;

        public ILil(Context context, String str, String str2, long j, PendingIntent pendingIntent, NotificationManagerCompat notificationManagerCompat, int i) {
            this.f17154LlIl = context;
            this.f17152IIiI = str;
            this.f17156lliiI1 = str2;
            this.f31314LLL = j;
            this.f17155iI1iI = pendingIntent;
            this.f17151I1L11L = notificationManagerCompat;
            this.f17153ILLIi = i;
        }

        @Override // iIilII1.ILL
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public void onResourceReady(Bitmap bitmap, i1.lLi1LL lli1ll) {
            if (bitmap == null || !bitmap.isRecycled()) {
                RemoteViews remoteViewsM13192il = lLi1LL.this.m13192il(this.f17154LlIl);
                remoteViewsM13192il.setImageViewBitmap(R$id.iv_notify_small, bitmap);
                remoteViewsM13192il.setTextViewText(R$id.tv_notify_title_small, this.f17152IIiI);
                remoteViewsM13192il.setTextViewText(R$id.tv_notify_content_small, this.f17156lliiI1);
                RemoteViews remoteViewsI11li1 = lLi1LL.this.I11li1(this.f17154LlIl);
                remoteViewsI11li1.setTextViewText(R$id.tv_notify_title_small, this.f17152IIiI);
                remoteViewsI11li1.setTextViewText(R$id.tv_notify_content_small, this.f17156lliiI1);
                this.f17151I1L11L.notify(this.f17153ILLIi, new NotificationCompat.Builder(this.f17154LlIl, "PUSH_NOTIFY_ID").setChannelId("PUSH_NOTIFY_ID").setSmallIcon(R$drawable.icon_notification).setWhen(this.f31314LLL).setAutoCancel(true).setContentTitle(this.f17152IIiI).setTicker(this.f17156lliiI1).setContentText(this.f17156lliiI1).setContentIntent(this.f17155iI1iI).setCustomContentView(remoteViewsI11li1).setCustomHeadsUpContentView(remoteViewsI11li1).setCustomBigContentView(remoteViewsM13192il).build());
            }
        }

        @Override // iIilII1.IL1Iii, iIilII1.ILL
        public void onLoadFailed(Drawable drawable) {
            super.onLoadFailed(drawable);
            lLi1LL.this.m13188Ll1(this.f17151I1L11L, this.f17154LlIl, this.f17152IIiI, this.f17156lliiI1, this.f31314LLL, this.f17155iI1iI, this.f17153ILLIi);
        }
    }

    /* JADX INFO: renamed from: lili.l丨Li1LL$I丨L, reason: invalid class name */
    public class IL extends L11I {

        /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
        public final /* synthetic */ long f17158I1L11L;

        /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
        public final /* synthetic */ String f17159IIiI;

        /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
        public final /* synthetic */ PendingIntent f17160ILLIi;

        /* JADX INFO: renamed from: LLL, reason: collision with root package name */
        public final /* synthetic */ String f31315LLL;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public final /* synthetic */ Context f17161LlIl;

        /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
        public final /* synthetic */ String f17162iI1iI;

        /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
        public final /* synthetic */ NotificationManagerCompat f31317iIilII1;

        /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
        public final /* synthetic */ String f17163lliiI1;

        /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
        public final /* synthetic */ int f17164li11;

        public IL(Context context, String str, String str2, String str3, String str4, long j, PendingIntent pendingIntent, int i, NotificationManagerCompat notificationManagerCompat) {
            this.f17161LlIl = context;
            this.f17159IIiI = str;
            this.f17163lliiI1 = str2;
            this.f31315LLL = str3;
            this.f17162iI1iI = str4;
            this.f17158I1L11L = j;
            this.f17160ILLIi = pendingIntent;
            this.f17164li11 = i;
            this.f31317iIilII1 = notificationManagerCompat;
        }

        @Override // iIilII1.ILL
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public void onResourceReady(Bitmap bitmap, i1.lLi1LL lli1ll) {
            if (bitmap == null || !bitmap.isRecycled()) {
                RemoteViews remoteViewsM13191llL1ii = lLi1LL.this.m13191llL1ii(this.f17161LlIl);
                if ("5".equals(this.f17159IIiI)) {
                    remoteViewsM13191llL1ii.setImageViewResource(R$id.iv_tag, R$drawable.ic_hot_notifi);
                } else if ("6".equals(this.f17159IIiI)) {
                    remoteViewsM13191llL1ii.setImageViewResource(R$id.iv_tag, R$drawable.ic_new_notifi);
                } else if ("7".equals(this.f17159IIiI)) {
                    remoteViewsM13191llL1ii.setImageViewResource(R$id.iv_tag, R$drawable.ic_free_notifi);
                }
                remoteViewsM13191llL1ii.setImageViewBitmap(R$id.iv_notify_small, bitmap);
                remoteViewsM13191llL1ii.setTextViewText(R$id.tv_notify_title_small, this.f17163lliiI1);
                remoteViewsM13191llL1ii.setTextViewText(R$id.tv_notify_content_small, this.f31315LLL);
                if ("19".equals(this.f17162iI1iI)) {
                    remoteViewsM13191llL1ii.setTextViewText(R$id.tv_go, this.f17161LlIl.getString(R$string.key46_finovel));
                } else {
                    remoteViewsM13191llL1ii.setTextViewText(R$id.tv_go, this.f17161LlIl.getString(R$string.key45_finovel));
                }
                RemoteViews remoteViewsIIi1 = lLi1LL.this.iIi1(this.f17161LlIl);
                RemoteViews remoteViewsIIlLiL = lLi1LL.this.iIlLiL(this.f17161LlIl);
                if ("5".equals(this.f17159IIiI)) {
                    remoteViewsIIi1.setImageViewResource(R$id.iv_tag, R$drawable.ic_hot_notifi);
                    remoteViewsIIlLiL.setImageViewResource(R$id.iv_tag, R$drawable.ic_hot_notifi);
                } else if ("6".equals(this.f17159IIiI)) {
                    remoteViewsIIi1.setImageViewResource(R$id.iv_tag, R$drawable.ic_new_notifi);
                    remoteViewsIIlLiL.setImageViewResource(R$id.iv_tag, R$drawable.ic_new_notifi);
                } else if ("7".equals(this.f17159IIiI)) {
                    remoteViewsIIi1.setImageViewResource(R$id.iv_tag, R$drawable.ic_free_notifi);
                    remoteViewsIIlLiL.setImageViewResource(R$id.iv_tag, R$drawable.ic_free_notifi);
                }
                remoteViewsIIi1.setImageViewBitmap(R$id.iv_notify_small, bitmap);
                remoteViewsIIi1.setTextViewText(R$id.tv_notify_title_small, this.f17163lliiI1);
                remoteViewsIIi1.setTextViewText(R$id.tv_notify_content_small, this.f31315LLL);
                remoteViewsIIlLiL.setImageViewBitmap(R$id.iv_notify_small, bitmap);
                remoteViewsIIlLiL.setTextViewText(R$id.tv_notify_title_small, this.f17163lliiI1);
                remoteViewsIIlLiL.setTextViewText(R$id.tv_notify_content_small, this.f31315LLL);
                this.f31317iIilII1.notify(this.f17164li11, new NotificationCompat.Builder(this.f17161LlIl, "PUSH_NOTIFY_ID").setChannelId("PUSH_NOTIFY_ID").setSmallIcon(R$drawable.icon_notification).setWhen(this.f17158I1L11L).setAutoCancel(true).setContentTitle(this.f17163lliiI1).setTicker(this.f31315LLL).setContentText(this.f31315LLL).setContentIntent(this.f17160ILLIi).setContent(remoteViewsM13191llL1ii).setOngoing(false).setCustomBigContentView(remoteViewsM13191llL1ii).setCustomHeadsUpContentView(remoteViewsIIi1).setCustomContentView(remoteViewsIIlLiL).setGroup(this.f17164li11 + CmcdData.STREAMING_FORMAT_SS).build());
            }
        }

        @Override // iIilII1.IL1Iii, iIilII1.ILL
        public void onLoadFailed(Drawable drawable) {
            super.onLoadFailed(drawable);
            lLi1LL.this.m13188Ll1(this.f31317iIilII1, this.f17161LlIl, this.f17163lliiI1, this.f31315LLL, this.f17158I1L11L, this.f17160ILLIi, this.f17164li11);
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static void m13184L11I(Context context) {
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
            if (notificationManager.getNotificationChannel("PUSH_NOTIFY_ID") == null) {
                notificationManager.createNotificationChannel(IiL.IL1Iii("PUSH_NOTIFY_ID", "PUSH_NOTIFY_NAME", 4));
            }
        }
    }

    public void I11L(int i, Context context, String str, String str2, PushMessageResponse pushMessageResponse) {
        Intent intentILil = llliI.ILil(context, "" + i, pushMessageResponse.getUrl(), pushMessageResponse.getExtra());
        if (intentILil != null) {
            llliI(context, str, str2, intentILil, pushMessageResponse);
        }
    }

    public final RemoteViews I11li1(Context context) {
        return new RemoteViews(context.getPackageName(), R$layout.notify_small_layout);
    }

    public final RemoteViews Lil(Context context) {
        return new RemoteViews(context.getPackageName(), R$layout.notify_right_image_layout);
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final void m13188Ll1(NotificationManagerCompat notificationManagerCompat, Context context, String str, String str2, long j, PendingIntent pendingIntent, int i) {
        notificationManagerCompat.notify(i, new NotificationCompat.Builder(context, "PUSH_NOTIFY_ID").setChannelId("PUSH_NOTIFY_ID").setSmallIcon(R$drawable.icon_notification).setWhen(j).setAutoCancel(true).setContentTitle(str).setTicker(str2).setContentText(str2).setContentIntent(pendingIntent).build());
    }

    public final RemoteViews iIi1(Context context) {
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R$layout.notify_short_small_layout);
        if (Build.VERSION.SDK_INT >= 31) {
            remoteViews.setViewLayoutHeight(R$id.notification_root, 64.0f, 1);
        }
        return remoteViews;
    }

    public final RemoteViews iIlLiL(Context context) {
        return new RemoteViews(context.getPackageName(), R$layout.notify_short_small_fold_layout);
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final RemoteViews m13189lIiI(Context context) {
        return new RemoteViews(context.getPackageName(), R$layout.notify_left_image_layout);
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final RemoteViews m13191llL1ii(Context context) {
        return new RemoteViews(context.getPackageName(), R$layout.notify_short_big_layout);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final RemoteViews m13192il(Context context) {
        return new RemoteViews(context.getPackageName(), R$layout.notify_big_article_layout);
    }

    public final void ILL(NotificationManagerCompat notificationManagerCompat, Context context, String str, String str2, long j, PendingIntent pendingIntent, int i, String str3) {
        com.bumptech.glide.ILil.I11li1(context).ILil().m4202l1L(str3).m4195IL1iLI(new ILil(context, str, str2, j, pendingIntent, notificationManagerCompat, i));
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final void m13187ILl(NotificationManagerCompat notificationManagerCompat, Context context, String str, String str2, long j, PendingIntent pendingIntent, int i, String str3) {
        com.bumptech.glide.ILil.I11li1(context).ILil().m4202l1L(str3).m4195IL1iLI(new IL1Iii(context, str, str2, j, pendingIntent, notificationManagerCompat, i));
    }

    public final void LlLI1(NotificationManagerCompat notificationManagerCompat, Context context, String str, String str2, long j, PendingIntent pendingIntent, int i, String str3) {
        com.bumptech.glide.ILil.I11li1(context).ILil().m4202l1L(str3).m4195IL1iLI(new I1I(context, str, str2, j, pendingIntent, notificationManagerCompat, i));
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final void m13190lIlii(NotificationManagerCompat notificationManagerCompat, Context context, String str, String str2, long j, PendingIntent pendingIntent, int i, String str3, String str4, String str5) {
        com.bumptech.glide.ILil.I11li1(context).ILil().m4202l1L(str3).m4195IL1iLI(new IL(context, str4, str, str2, str5, j, pendingIntent, i, notificationManagerCompat));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void llliI(android.content.Context r15, java.lang.String r16, java.lang.String r17, android.content.Intent r18, com.novelah.service.PushMessageResponse r19) {
        /*
            Method dump skipped, instruction units count: 352
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: lili.lLi1LL.llliI(android.content.Context, java.lang.String, java.lang.String, android.content.Intent, com.novelah.service.PushMessageResponse):void");
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public void m13193lL(Context context, String str, String str2) {
        try {
            m13184L11I(context);
            LogUtil.INSTANCE.e(str2);
            PushMessageResponse pushMessageResponse = PushMessageResponse.getclazz(str2);
            I11L(Integer.parseInt(pushMessageResponse.getType()), context, str, pushMessageResponse.getContent(), pushMessageResponse);
        } catch (Exception e) {
            LogUtil.INSTANCE.e("" + e.getMessage());
        }
    }
}
