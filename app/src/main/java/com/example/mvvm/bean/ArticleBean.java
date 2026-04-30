package com.example.mvvm.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.C;
import androidx.privacysandbox.ads.adservices.adid.IL1Iii;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.novelah.util.EventUtils;
import com.tapjoy.TJAdUnitConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.android.parcel.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
@Parcelize
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\bV\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0095\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\b\u0012\u0006\u0010\u0011\u001a\u00020\u0005\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0003\u0012\u0006\u0010\u0016\u001a\u00020\u0005\u0012\u0006\u0010\u0017\u001a\u00020\u0003\u0012\u0006\u0010\u0018\u001a\u00020\u0003\u0012\u0006\u0010\u0019\u001a\u00020\u001a\u0012\u0006\u0010\u001b\u001a\u00020\u0005\u0012\u0006\u0010\u001c\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u0003\u0012\u0006\u0010\u001e\u001a\u00020\u0005\u0012\u0006\u0010\u001f\u001a\u00020\u0003\u0012\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!\u0012\u0006\u0010#\u001a\u00020\u0003\u0012\u0006\u0010$\u001a\u00020\u0005\u0012\u0006\u0010%\u001a\u00020\u0005\u0012\u0006\u0010&\u001a\u00020\u0005\u0012\u0006\u0010'\u001a\u00020\u0005\u0012\u0006\u0010(\u001a\u00020\b¢\u0006\u0004\b)\u0010*J\t\u0010T\u001a\u00020\u0003HÆ\u0003J\t\u0010U\u001a\u00020\u0005HÆ\u0003J\t\u0010V\u001a\u00020\u0003HÆ\u0003J\t\u0010W\u001a\u00020\bHÆ\u0003J\t\u0010X\u001a\u00020\u0005HÆ\u0003J\t\u0010Y\u001a\u00020\u0003HÆ\u0003J\t\u0010Z\u001a\u00020\bHÆ\u0003J\t\u0010[\u001a\u00020\u0005HÆ\u0003J\t\u0010\\\u001a\u00020\u0003HÆ\u0003J\t\u0010]\u001a\u00020\u0003HÆ\u0003J\t\u0010^\u001a\u00020\u0003HÆ\u0003J\t\u0010_\u001a\u00020\bHÆ\u0003J\t\u0010`\u001a\u00020\u0005HÆ\u0003J\t\u0010a\u001a\u00020\u0003HÆ\u0003J\t\u0010b\u001a\u00020\u0003HÆ\u0003J\t\u0010c\u001a\u00020\u0003HÆ\u0003J\t\u0010d\u001a\u00020\u0003HÆ\u0003J\t\u0010e\u001a\u00020\u0005HÆ\u0003J\t\u0010f\u001a\u00020\u0003HÆ\u0003J\t\u0010g\u001a\u00020\u0003HÆ\u0003J\t\u0010h\u001a\u00020\u001aHÆ\u0003J\t\u0010i\u001a\u00020\u0005HÆ\u0003J\t\u0010j\u001a\u00020\u001aHÆ\u0003J\t\u0010k\u001a\u00020\u0003HÆ\u0003J\t\u0010l\u001a\u00020\u0005HÆ\u0003J\t\u0010m\u001a\u00020\u0003HÆ\u0003J\u000f\u0010n\u001a\b\u0012\u0004\u0012\u00020\"0!HÆ\u0003J\t\u0010o\u001a\u00020\u0003HÆ\u0003J\t\u0010p\u001a\u00020\u0005HÆ\u0003J\t\u0010q\u001a\u00020\u0005HÆ\u0003J\t\u0010r\u001a\u00020\u0005HÆ\u0003J\t\u0010s\u001a\u00020\u0005HÆ\u0003J\t\u0010t\u001a\u00020\bHÆ\u0003JÙ\u0002\u0010u\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\b2\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00052\b\b\u0002\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u00052\b\b\u0002\u0010\u001c\u001a\u00020\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u00032\b\b\u0002\u0010\u001e\u001a\u00020\u00052\b\b\u0002\u0010\u001f\u001a\u00020\u00032\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!2\b\b\u0002\u0010#\u001a\u00020\u00032\b\b\u0002\u0010$\u001a\u00020\u00052\b\b\u0002\u0010%\u001a\u00020\u00052\b\b\u0002\u0010&\u001a\u00020\u00052\b\b\u0002\u0010'\u001a\u00020\u00052\b\b\u0002\u0010(\u001a\u00020\bHÆ\u0001J\u0006\u0010v\u001a\u00020\u0005J\u0013\u0010w\u001a\u00020\b2\b\u0010x\u001a\u0004\u0018\u00010yHÖ\u0003J\t\u0010z\u001a\u00020\u0005HÖ\u0001J\t\u0010{\u001a\u00020\u0003HÖ\u0001J\u0017\u0010|\u001a\u00020}2\u0006\u0010~\u001a\u00020\u007f2\u0007\u0010\u0080\u0001\u001a\u00020\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010,R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b2\u0010.R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010,R\u001a\u0010\u000b\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00101\"\u0004\b5\u00106R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b7\u0010.R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b8\u0010,R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b9\u0010,R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b:\u0010,R\u0011\u0010\u0010\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b;\u00101R\u0011\u0010\u0011\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b<\u0010.R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b=\u0010,R\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b>\u0010,R\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b?\u0010,R\u0011\u0010\u0015\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b@\u0010,R\u0011\u0010\u0016\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bA\u0010.R\u0011\u0010\u0017\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bB\u0010,R\u0011\u0010\u0018\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bC\u0010,R\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\bD\u0010ER\u0011\u0010\u001b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bF\u0010.R\u0011\u0010\u001c\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\bG\u0010ER\u0011\u0010\u001d\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bH\u0010,R\u0011\u0010\u001e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bI\u0010.R\u0011\u0010\u001f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010,R\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!¢\u0006\b\n\u0000\u001a\u0004\bK\u0010LR\u0011\u0010#\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bM\u0010,R\u0011\u0010$\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bN\u0010.R\u0011\u0010%\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bO\u0010.R\u0011\u0010&\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bP\u0010.R\u0011\u0010'\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010.R\u001a\u0010(\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bR\u00101\"\u0004\bS\u00106¨\u0006\u0081\u0001"}, d2 = {"Lcom/example/mvvm/bean/ArticleBean;", "Landroid/os/Parcelable;", "apkLink", "", "audit", "", EventUtils.AUTHOR, "canEdit", "", "chapterId", "chapterName", "collect", "courseId", "desc", "descMd", "envelopePic", "fresh", "id", "link", "niceDate", "niceShareDate", "origin", "originId", "prefix", "projectLink", "publishTime", "", "selfVisible", "shareDate", "shareUser", "superChapterId", "superChapterName", "tags", "", "Lcom/example/mvvm/bean/TagBean;", "title", "type", "userId", TJAdUnitConstants.String.VISIBLE, "zan", "stick", "<init>", "(Ljava/lang/String;ILjava/lang/String;ZILjava/lang/String;ZILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;JIJLjava/lang/String;ILjava/lang/String;Ljava/util/List;Ljava/lang/String;IIIIZ)V", "getApkLink", "()Ljava/lang/String;", "getAudit", "()I", "getAuthor", "getCanEdit", "()Z", "getChapterId", "getChapterName", "getCollect", "setCollect", "(Z)V", "getCourseId", "getDesc", "getDescMd", "getEnvelopePic", "getFresh", "getId", "getLink", "getNiceDate", "getNiceShareDate", "getOrigin", "getOriginId", "getPrefix", "getProjectLink", "getPublishTime", "()J", "getSelfVisible", "getShareDate", "getShareUser", "getSuperChapterId", "getSuperChapterName", "getTags", "()Ljava/util/List;", "getTitle", "getType", "getUserId", "getVisible", "getZan", "getStick", "setStick", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "copy", "describeContents", "equals", "other", "", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "kotlin_mvvm_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ArticleBean implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<ArticleBean> CREATOR = new Creator();

    @NotNull
    private final String apkLink;
    private final int audit;

    @NotNull
    private final String author;
    private final boolean canEdit;
    private final int chapterId;

    @NotNull
    private final String chapterName;
    private boolean collect;
    private final int courseId;

    @NotNull
    private final String desc;

    @NotNull
    private final String descMd;

    @NotNull
    private final String envelopePic;
    private final boolean fresh;
    private final int id;

    @NotNull
    private final String link;

    @NotNull
    private final String niceDate;

    @NotNull
    private final String niceShareDate;

    @NotNull
    private final String origin;
    private final int originId;

    @NotNull
    private final String prefix;

    @NotNull
    private final String projectLink;
    private final long publishTime;
    private final int selfVisible;
    private final long shareDate;

    @NotNull
    private final String shareUser;
    private boolean stick;
    private final int superChapterId;

    @NotNull
    private final String superChapterName;

    @NotNull
    private final List<TagBean> tags;

    @NotNull
    private final String title;
    private final int type;
    private final int userId;
    private final int visible;
    private final int zan;

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ArticleBean> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ArticleBean createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            int i = parcel.readInt();
            String string2 = parcel.readString();
            boolean z2 = true;
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = true;
                z2 = false;
            }
            int i2 = parcel.readInt();
            String string3 = parcel.readString();
            boolean z3 = parcel.readInt() != 0 ? z : false;
            int i3 = parcel.readInt();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            boolean z4 = parcel.readInt() != 0 ? z : false;
            int i4 = parcel.readInt();
            String string7 = parcel.readString();
            String string8 = parcel.readString();
            String string9 = parcel.readString();
            String string10 = parcel.readString();
            int i5 = parcel.readInt();
            String string11 = parcel.readString();
            String string12 = parcel.readString();
            long j = parcel.readLong();
            int i6 = parcel.readInt();
            long j2 = parcel.readLong();
            String string13 = parcel.readString();
            int i7 = parcel.readInt();
            String string14 = parcel.readString();
            int i8 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i8);
            int i9 = 0;
            while (i9 != i8) {
                arrayList.add(TagBean.CREATOR.createFromParcel(parcel));
                i9++;
                i8 = i8;
            }
            return new ArticleBean(string, i, string2, z2, i2, string3, z3, i3, string4, string5, string6, z4, i4, string7, string8, string9, string10, i5, string11, string12, j, i6, j2, string13, i7, string14, arrayList, parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ArticleBean[] newArray(int i) {
            return new ArticleBean[i];
        }
    }

    public ArticleBean(@NotNull String apkLink, int i, @NotNull String author, boolean z, int i2, @NotNull String chapterName, boolean z2, int i3, @NotNull String desc, @NotNull String descMd, @NotNull String envelopePic, boolean z3, int i4, @NotNull String link, @NotNull String niceDate, @NotNull String niceShareDate, @NotNull String origin, int i5, @NotNull String prefix, @NotNull String projectLink, long j, int i6, long j2, @NotNull String shareUser, int i7, @NotNull String superChapterName, @NotNull List<TagBean> tags, @NotNull String title, int i8, int i9, int i10, int i11, boolean z4) {
        Intrinsics.checkNotNullParameter(apkLink, "apkLink");
        Intrinsics.checkNotNullParameter(author, "author");
        Intrinsics.checkNotNullParameter(chapterName, "chapterName");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(descMd, "descMd");
        Intrinsics.checkNotNullParameter(envelopePic, "envelopePic");
        Intrinsics.checkNotNullParameter(link, "link");
        Intrinsics.checkNotNullParameter(niceDate, "niceDate");
        Intrinsics.checkNotNullParameter(niceShareDate, "niceShareDate");
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        Intrinsics.checkNotNullParameter(projectLink, "projectLink");
        Intrinsics.checkNotNullParameter(shareUser, "shareUser");
        Intrinsics.checkNotNullParameter(superChapterName, "superChapterName");
        Intrinsics.checkNotNullParameter(tags, "tags");
        Intrinsics.checkNotNullParameter(title, "title");
        this.apkLink = apkLink;
        this.audit = i;
        this.author = author;
        this.canEdit = z;
        this.chapterId = i2;
        this.chapterName = chapterName;
        this.collect = z2;
        this.courseId = i3;
        this.desc = desc;
        this.descMd = descMd;
        this.envelopePic = envelopePic;
        this.fresh = z3;
        this.id = i4;
        this.link = link;
        this.niceDate = niceDate;
        this.niceShareDate = niceShareDate;
        this.origin = origin;
        this.originId = i5;
        this.prefix = prefix;
        this.projectLink = projectLink;
        this.publishTime = j;
        this.selfVisible = i6;
        this.shareDate = j2;
        this.shareUser = shareUser;
        this.superChapterId = i7;
        this.superChapterName = superChapterName;
        this.tags = tags;
        this.title = title;
        this.type = i8;
        this.userId = i9;
        this.visible = i10;
        this.zan = i11;
        this.stick = z4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ArticleBean copy$default(ArticleBean articleBean, String str, int i, String str2, boolean z, int i2, String str3, boolean z2, int i3, String str4, String str5, String str6, boolean z3, int i4, String str7, String str8, String str9, String str10, int i5, String str11, String str12, long j, int i6, long j2, String str13, int i7, String str14, List list, String str15, int i8, int i9, int i10, int i11, boolean z4, int i12, int i13, Object obj) {
        boolean z5;
        int i14;
        String str16;
        String str17;
        long j3;
        int i15;
        long j4;
        String str18;
        String str19;
        List list2;
        String str20;
        int i16;
        int i17;
        int i18;
        int i19;
        boolean z6;
        String str21;
        boolean z7;
        int i20;
        String str22;
        String str23;
        String str24;
        boolean z8;
        int i21;
        String str25;
        String str26;
        String str27;
        int i22;
        String str28;
        int i23;
        String str29;
        String str30 = (i12 & 1) != 0 ? articleBean.apkLink : str;
        int i24 = (i12 & 2) != 0 ? articleBean.audit : i;
        String str31 = (i12 & 4) != 0 ? articleBean.author : str2;
        boolean z9 = (i12 & 8) != 0 ? articleBean.canEdit : z;
        int i25 = (i12 & 16) != 0 ? articleBean.chapterId : i2;
        String str32 = (i12 & 32) != 0 ? articleBean.chapterName : str3;
        boolean z10 = (i12 & 64) != 0 ? articleBean.collect : z2;
        int i26 = (i12 & 128) != 0 ? articleBean.courseId : i3;
        String str33 = (i12 & 256) != 0 ? articleBean.desc : str4;
        String str34 = (i12 & 512) != 0 ? articleBean.descMd : str5;
        String str35 = (i12 & 1024) != 0 ? articleBean.envelopePic : str6;
        boolean z11 = (i12 & 2048) != 0 ? articleBean.fresh : z3;
        int i27 = (i12 & 4096) != 0 ? articleBean.id : i4;
        String str36 = (i12 & 8192) != 0 ? articleBean.link : str7;
        String str37 = str30;
        String str38 = (i12 & 16384) != 0 ? articleBean.niceDate : str8;
        String str39 = (i12 & 32768) != 0 ? articleBean.niceShareDate : str9;
        String str40 = (i12 & 65536) != 0 ? articleBean.origin : str10;
        int i28 = (i12 & 131072) != 0 ? articleBean.originId : i5;
        String str41 = (i12 & 262144) != 0 ? articleBean.prefix : str11;
        String str42 = (i12 & 524288) != 0 ? articleBean.projectLink : str12;
        String str43 = str38;
        long j5 = (i12 & 1048576) != 0 ? articleBean.publishTime : j;
        int i29 = (i12 & 2097152) != 0 ? articleBean.selfVisible : i6;
        long j6 = (i12 & 4194304) != 0 ? articleBean.shareDate : j2;
        String str44 = (i12 & 8388608) != 0 ? articleBean.shareUser : str13;
        int i30 = (i12 & 16777216) != 0 ? articleBean.superChapterId : i7;
        String str45 = str44;
        String str46 = (i12 & 33554432) != 0 ? articleBean.superChapterName : str14;
        List list3 = (i12 & 67108864) != 0 ? articleBean.tags : list;
        String str47 = (i12 & C.BUFFER_FLAG_FIRST_SAMPLE) != 0 ? articleBean.title : str15;
        int i31 = (i12 & 268435456) != 0 ? articleBean.type : i8;
        int i32 = (i12 & 536870912) != 0 ? articleBean.userId : i9;
        int i33 = (i12 & 1073741824) != 0 ? articleBean.visible : i10;
        int i34 = (i12 & Integer.MIN_VALUE) != 0 ? articleBean.zan : i11;
        if ((i13 & 1) != 0) {
            i14 = i34;
            z5 = articleBean.stick;
            str17 = str42;
            j3 = j5;
            i15 = i29;
            j4 = j6;
            str18 = str45;
            str19 = str46;
            list2 = list3;
            str20 = str47;
            i16 = i31;
            i17 = i32;
            i18 = i33;
            i19 = i30;
            str21 = str32;
            z7 = z10;
            i20 = i26;
            str22 = str33;
            str23 = str34;
            str24 = str35;
            z8 = z11;
            i21 = i27;
            str25 = str36;
            str26 = str39;
            str27 = str40;
            i22 = i28;
            str16 = str41;
            str28 = str43;
            i23 = i24;
            str29 = str31;
            z6 = z9;
        } else {
            z5 = z4;
            i14 = i34;
            str16 = str41;
            str17 = str42;
            j3 = j5;
            i15 = i29;
            j4 = j6;
            str18 = str45;
            str19 = str46;
            list2 = list3;
            str20 = str47;
            i16 = i31;
            i17 = i32;
            i18 = i33;
            i19 = i30;
            z6 = z9;
            str21 = str32;
            z7 = z10;
            i20 = i26;
            str22 = str33;
            str23 = str34;
            str24 = str35;
            z8 = z11;
            i21 = i27;
            str25 = str36;
            str26 = str39;
            str27 = str40;
            i22 = i28;
            str28 = str43;
            i23 = i24;
            str29 = str31;
        }
        return articleBean.copy(str37, i23, str29, z6, i25, str21, z7, i20, str22, str23, str24, z8, i21, str25, str28, str26, str27, i22, str16, str17, j3, i15, j4, str18, i19, str19, list2, str20, i16, i17, i18, i14, z5);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getApkLink() {
        return this.apkLink;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getDescMd() {
        return this.descMd;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getEnvelopePic() {
        return this.envelopePic;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getFresh() {
        return this.fresh;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final int getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getLink() {
        return this.link;
    }

    @NotNull
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getNiceDate() {
        return this.niceDate;
    }

    @NotNull
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getNiceShareDate() {
        return this.niceShareDate;
    }

    @NotNull
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getOrigin() {
        return this.origin;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final int getOriginId() {
        return this.originId;
    }

    @NotNull
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getPrefix() {
        return this.prefix;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getAudit() {
        return this.audit;
    }

    @NotNull
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getProjectLink() {
        return this.projectLink;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final long getPublishTime() {
        return this.publishTime;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final int getSelfVisible() {
        return this.selfVisible;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final long getShareDate() {
        return this.shareDate;
    }

    @NotNull
    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getShareUser() {
        return this.shareUser;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final int getSuperChapterId() {
        return this.superChapterId;
    }

    @NotNull
    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getSuperChapterName() {
        return this.superChapterName;
    }

    @NotNull
    public final List<TagBean> component27() {
        return this.tags;
    }

    @NotNull
    /* JADX INFO: renamed from: component28, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final int getType() {
        return this.type;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAuthor() {
        return this.author;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final int getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: component31, reason: from getter */
    public final int getVisible() {
        return this.visible;
    }

    /* JADX INFO: renamed from: component32, reason: from getter */
    public final int getZan() {
        return this.zan;
    }

    /* JADX INFO: renamed from: component33, reason: from getter */
    public final boolean getStick() {
        return this.stick;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getCanEdit() {
        return this.canEdit;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getChapterId() {
        return this.chapterId;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getChapterName() {
        return this.chapterName;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getCollect() {
        return this.collect;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getCourseId() {
        return this.courseId;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getDesc() {
        return this.desc;
    }

    @NotNull
    public final ArticleBean copy(@NotNull String apkLink, int audit, @NotNull String author, boolean canEdit, int chapterId, @NotNull String chapterName, boolean collect, int courseId, @NotNull String desc, @NotNull String descMd, @NotNull String envelopePic, boolean fresh, int id, @NotNull String link, @NotNull String niceDate, @NotNull String niceShareDate, @NotNull String origin, int originId, @NotNull String prefix, @NotNull String projectLink, long publishTime, int selfVisible, long shareDate, @NotNull String shareUser, int superChapterId, @NotNull String superChapterName, @NotNull List<TagBean> tags, @NotNull String title, int type, int userId, int visible, int zan, boolean stick) {
        Intrinsics.checkNotNullParameter(apkLink, "apkLink");
        Intrinsics.checkNotNullParameter(author, "author");
        Intrinsics.checkNotNullParameter(chapterName, "chapterName");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(descMd, "descMd");
        Intrinsics.checkNotNullParameter(envelopePic, "envelopePic");
        Intrinsics.checkNotNullParameter(link, "link");
        Intrinsics.checkNotNullParameter(niceDate, "niceDate");
        Intrinsics.checkNotNullParameter(niceShareDate, "niceShareDate");
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        Intrinsics.checkNotNullParameter(projectLink, "projectLink");
        Intrinsics.checkNotNullParameter(shareUser, "shareUser");
        Intrinsics.checkNotNullParameter(superChapterName, "superChapterName");
        Intrinsics.checkNotNullParameter(tags, "tags");
        Intrinsics.checkNotNullParameter(title, "title");
        return new ArticleBean(apkLink, audit, author, canEdit, chapterId, chapterName, collect, courseId, desc, descMd, envelopePic, fresh, id, link, niceDate, niceShareDate, origin, originId, prefix, projectLink, publishTime, selfVisible, shareDate, shareUser, superChapterId, superChapterName, tags, title, type, userId, visible, zan, stick);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ArticleBean)) {
            return false;
        }
        ArticleBean articleBean = (ArticleBean) other;
        return Intrinsics.areEqual(this.apkLink, articleBean.apkLink) && this.audit == articleBean.audit && Intrinsics.areEqual(this.author, articleBean.author) && this.canEdit == articleBean.canEdit && this.chapterId == articleBean.chapterId && Intrinsics.areEqual(this.chapterName, articleBean.chapterName) && this.collect == articleBean.collect && this.courseId == articleBean.courseId && Intrinsics.areEqual(this.desc, articleBean.desc) && Intrinsics.areEqual(this.descMd, articleBean.descMd) && Intrinsics.areEqual(this.envelopePic, articleBean.envelopePic) && this.fresh == articleBean.fresh && this.id == articleBean.id && Intrinsics.areEqual(this.link, articleBean.link) && Intrinsics.areEqual(this.niceDate, articleBean.niceDate) && Intrinsics.areEqual(this.niceShareDate, articleBean.niceShareDate) && Intrinsics.areEqual(this.origin, articleBean.origin) && this.originId == articleBean.originId && Intrinsics.areEqual(this.prefix, articleBean.prefix) && Intrinsics.areEqual(this.projectLink, articleBean.projectLink) && this.publishTime == articleBean.publishTime && this.selfVisible == articleBean.selfVisible && this.shareDate == articleBean.shareDate && Intrinsics.areEqual(this.shareUser, articleBean.shareUser) && this.superChapterId == articleBean.superChapterId && Intrinsics.areEqual(this.superChapterName, articleBean.superChapterName) && Intrinsics.areEqual(this.tags, articleBean.tags) && Intrinsics.areEqual(this.title, articleBean.title) && this.type == articleBean.type && this.userId == articleBean.userId && this.visible == articleBean.visible && this.zan == articleBean.zan && this.stick == articleBean.stick;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((this.apkLink.hashCode() * 31) + this.audit) * 31) + this.author.hashCode()) * 31) + IL1Iii.IL1Iii(this.canEdit)) * 31) + this.chapterId) * 31) + this.chapterName.hashCode()) * 31) + IL1Iii.IL1Iii(this.collect)) * 31) + this.courseId) * 31) + this.desc.hashCode()) * 31) + this.descMd.hashCode()) * 31) + this.envelopePic.hashCode()) * 31) + IL1Iii.IL1Iii(this.fresh)) * 31) + this.id) * 31) + this.link.hashCode()) * 31) + this.niceDate.hashCode()) * 31) + this.niceShareDate.hashCode()) * 31) + this.origin.hashCode()) * 31) + this.originId) * 31) + this.prefix.hashCode()) * 31) + this.projectLink.hashCode()) * 31) + androidx.collection.IL1Iii.IL1Iii(this.publishTime)) * 31) + this.selfVisible) * 31) + androidx.collection.IL1Iii.IL1Iii(this.shareDate)) * 31) + this.shareUser.hashCode()) * 31) + this.superChapterId) * 31) + this.superChapterName.hashCode()) * 31) + this.tags.hashCode()) * 31) + this.title.hashCode()) * 31) + this.type) * 31) + this.userId) * 31) + this.visible) * 31) + this.zan) * 31) + IL1Iii.IL1Iii(this.stick);
    }

    @NotNull
    public String toString() {
        return "ArticleBean(apkLink=" + this.apkLink + ", audit=" + this.audit + ", author=" + this.author + ", canEdit=" + this.canEdit + ", chapterId=" + this.chapterId + ", chapterName=" + this.chapterName + ", collect=" + this.collect + ", courseId=" + this.courseId + ", desc=" + this.desc + ", descMd=" + this.descMd + ", envelopePic=" + this.envelopePic + ", fresh=" + this.fresh + ", id=" + this.id + ", link=" + this.link + ", niceDate=" + this.niceDate + ", niceShareDate=" + this.niceShareDate + ", origin=" + this.origin + ", originId=" + this.originId + ", prefix=" + this.prefix + ", projectLink=" + this.projectLink + ", publishTime=" + this.publishTime + ", selfVisible=" + this.selfVisible + ", shareDate=" + this.shareDate + ", shareUser=" + this.shareUser + ", superChapterId=" + this.superChapterId + ", superChapterName=" + this.superChapterName + ", tags=" + this.tags + ", title=" + this.title + ", type=" + this.type + ", userId=" + this.userId + ", visible=" + this.visible + ", zan=" + this.zan + ", stick=" + this.stick + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.apkLink);
        dest.writeInt(this.audit);
        dest.writeString(this.author);
        dest.writeInt(this.canEdit ? 1 : 0);
        dest.writeInt(this.chapterId);
        dest.writeString(this.chapterName);
        dest.writeInt(this.collect ? 1 : 0);
        dest.writeInt(this.courseId);
        dest.writeString(this.desc);
        dest.writeString(this.descMd);
        dest.writeString(this.envelopePic);
        dest.writeInt(this.fresh ? 1 : 0);
        dest.writeInt(this.id);
        dest.writeString(this.link);
        dest.writeString(this.niceDate);
        dest.writeString(this.niceShareDate);
        dest.writeString(this.origin);
        dest.writeInt(this.originId);
        dest.writeString(this.prefix);
        dest.writeString(this.projectLink);
        dest.writeLong(this.publishTime);
        dest.writeInt(this.selfVisible);
        dest.writeLong(this.shareDate);
        dest.writeString(this.shareUser);
        dest.writeInt(this.superChapterId);
        dest.writeString(this.superChapterName);
        List<TagBean> list = this.tags;
        dest.writeInt(list.size());
        Iterator<TagBean> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
        dest.writeString(this.title);
        dest.writeInt(this.type);
        dest.writeInt(this.userId);
        dest.writeInt(this.visible);
        dest.writeInt(this.zan);
        dest.writeInt(this.stick ? 1 : 0);
    }

    @NotNull
    public final String getApkLink() {
        return this.apkLink;
    }

    public final int getAudit() {
        return this.audit;
    }

    @NotNull
    public final String getAuthor() {
        return this.author;
    }

    public final boolean getCanEdit() {
        return this.canEdit;
    }

    public final int getChapterId() {
        return this.chapterId;
    }

    @NotNull
    public final String getChapterName() {
        return this.chapterName;
    }

    public final boolean getCollect() {
        return this.collect;
    }

    public final int getCourseId() {
        return this.courseId;
    }

    @NotNull
    public final String getDesc() {
        return this.desc;
    }

    @NotNull
    public final String getDescMd() {
        return this.descMd;
    }

    @NotNull
    public final String getEnvelopePic() {
        return this.envelopePic;
    }

    public final boolean getFresh() {
        return this.fresh;
    }

    public final int getId() {
        return this.id;
    }

    @NotNull
    public final String getLink() {
        return this.link;
    }

    @NotNull
    public final String getNiceDate() {
        return this.niceDate;
    }

    @NotNull
    public final String getNiceShareDate() {
        return this.niceShareDate;
    }

    @NotNull
    public final String getOrigin() {
        return this.origin;
    }

    public final int getOriginId() {
        return this.originId;
    }

    @NotNull
    public final String getPrefix() {
        return this.prefix;
    }

    @NotNull
    public final String getProjectLink() {
        return this.projectLink;
    }

    public final long getPublishTime() {
        return this.publishTime;
    }

    public final int getSelfVisible() {
        return this.selfVisible;
    }

    public final long getShareDate() {
        return this.shareDate;
    }

    @NotNull
    public final String getShareUser() {
        return this.shareUser;
    }

    public final boolean getStick() {
        return this.stick;
    }

    public final int getSuperChapterId() {
        return this.superChapterId;
    }

    @NotNull
    public final String getSuperChapterName() {
        return this.superChapterName;
    }

    @NotNull
    public final List<TagBean> getTags() {
        return this.tags;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final int getType() {
        return this.type;
    }

    public final int getUserId() {
        return this.userId;
    }

    public final int getVisible() {
        return this.visible;
    }

    public final int getZan() {
        return this.zan;
    }

    public final void setCollect(boolean z) {
        this.collect = z;
    }

    public final void setStick(boolean z) {
        this.stick = z;
    }
}
